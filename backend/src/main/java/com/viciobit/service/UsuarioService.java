package com.viciobit.service;

import com.viciobit.dto.CambiarRolDto;
import com.viciobit.dto.UsuarioActualizarDto;
import com.viciobit.dto.UsuarioDto;
import com.viciobit.exception.DatosInvalidosException;
import com.viciobit.exception.RecursoNotFoundException;
import com.viciobit.model.Rol;
import com.viciobit.model.Usuario;
import com.viciobit.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final String administradores;

    // viciobit.admins contiene los correos de los administradores separados por comas
    public UsuarioService(UsuarioRepository usuarioRepository,
                          @Value("${viciobit.admins:}") String administradores) {
        this.usuarioRepository = usuarioRepository;
        this.administradores = administradores;
    }

    // lo usa el filtro de autenticación: si es la primera vez que entra, crea el usuario
    @Transactional
    public Usuario obtenerOCrear(String uid, String email, String nombre) {
        Optional<Usuario> existente = usuarioRepository.findByUid(uid);
        if (existente.isPresent()) {
            return existente.get();
        }

        Usuario usuario = new Usuario();
        usuario.setUid(uid);
        usuario.setEmail(email);
        if (nombre == null || nombre.isBlank()) {
            usuario.setNombre(email);
        } else {
            usuario.setNombre(nombre);
        }
        usuario.setFechaAlta(LocalDate.now());
        if (esAdministrador(email)) {
            usuario.setRol(Rol.ADMIN);
        } else {
            usuario.setRol(Rol.CLIENTE);
        }

        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario buscarPorUid(String uid) {
        return usuarioRepository.findByUid(uid)
                .orElseThrow(() -> new RecursoNotFoundException("No existe el usuario"));
    }

    @Transactional(readOnly = true)
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("No existe el usuario " + id));
    }

    @Transactional(readOnly = true)
    public List<UsuarioDto> listar() {
        List<UsuarioDto> resultado = new ArrayList<>();
        for (Usuario usuario : usuarioRepository.findAll()) {
            resultado.add(aDto(usuario));
        }
        return resultado;
    }

    @Transactional
    public UsuarioDto actualizar(Usuario usuario, UsuarioActualizarDto entrada) {
        if (entrada.getNombre() == null || entrada.getNombre().isBlank()) {
            throw new DatosInvalidosException("El nombre es obligatorio");
        }
        usuario.setNombre(entrada.getNombre().trim());
        usuario.setDireccionEnvio(entrada.getDireccionEnvio());
        return aDto(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioDto cambiarRol(Long id, CambiarRolDto entrada) {
        Usuario usuario = buscarPorId(id);
        if (entrada.getRol() == null) {
            throw new DatosInvalidosException("Hay que indicar el rol");
        }
        usuario.setRol(entrada.getRol());
        return aDto(usuarioRepository.save(usuario));
    }

    public UsuarioDto aDto(Usuario usuario) {
        UsuarioDto dto = new UsuarioDto();
        dto.setId(usuario.getId());
        dto.setEmail(usuario.getEmail());
        dto.setNombre(usuario.getNombre());
        dto.setDireccionEnvio(usuario.getDireccionEnvio());
        dto.setRol(usuario.getRol());
        dto.setFechaAlta(usuario.getFechaAlta());
        return dto;
    }

    private boolean esAdministrador(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        String[] lista = administradores.split(",");
        for (String admin : lista) {
            if (admin.trim().equalsIgnoreCase(email.trim())) {
                return true;
            }
        }
        return false;
    }
}