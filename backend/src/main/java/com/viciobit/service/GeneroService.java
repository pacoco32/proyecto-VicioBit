package com.viciobit.service;

import com.viciobit.dto.GeneroCrearDTO;
import com.viciobit.dto.GeneroDTO;
import com.viciobit.dto.VideojuegoFiltroDTO;
import com.viciobit.dto.VideojuegoResumenDto;
import com.viciobit.exception.ConflictoException;
import com.viciobit.exception.DatosInvalidosException;
import com.viciobit.exception.RecursoNotFoundException;
import com.viciobit.model.Genero;
import com.viciobit.repository.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GeneroService {

    //Repositorio para acceder a los generos almacenados en la BBDD
    @Autowired
    private GeneroRepository generoRepository;

    //Dependencia para comprobar si hay videojuegos asociados antes de eliminar un genero
    @Lazy
    @Autowired
    private VideojuegoService videojuegoService;

    //Muestra los generos
    public List<GeneroDTO> listarGeneros() {
        List<GeneroDTO> listaGeneros = new ArrayList<>();

        for (Genero genero : generoRepository.findAll()) {
            GeneroDTO generoDTO = new GeneroDTO(
                    genero.getId(),
                    genero.getNombre(),
                    genero.getDescripcion()
            );

            listaGeneros.add(generoDTO);
        }

        return listaGeneros;
    }

    //Busca por ID un genero y devuelve su modelo para futuros usos
    public Genero buscarPorId(Long id) {
        return generoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Genero no encontrado"));
    }

    //Busca genero y devuelve su DTO para que el controller no trabaje directamente con el modelo
    public GeneroDTO buscarGeneroId(Long id) {
        Genero genero = buscarPorId(id);

        return new GeneroDTO(genero.getId(), genero.getNombre(), genero.getDescripcion());
    }

    //Videojuegos activos de un genero (404 si el género no existe)
    public List<VideojuegoResumenDto> listarVideojuegosDeGenero(Long id) {
        buscarPorId(id);

        VideojuegoFiltroDTO filtros = new VideojuegoFiltroDTO();
        filtros.setGeneroId(id);

        return videojuegoService.listarFiltrados(filtros);
    }

    //Crear un genero
    public GeneroDTO crearGenero(GeneroCrearDTO generoCrearDTO) {

        validacionNombre(generoCrearDTO.getNombre());
        validacionDuplicado(generoCrearDTO.getNombre(), null);

        Genero genero = new Genero();
        genero.setNombre(generoCrearDTO.getNombre());
        genero.setDescripcion(generoCrearDTO.getDescripcion());

        genero = generoRepository.save(genero);

        return new GeneroDTO(genero.getId(), genero.getNombre(), genero.getDescripcion());
    }

    //Validación de nombre
    public void validacionNombre(String nombre) {

        //isBlank() reconoce espacios en blanco
        if (nombre == null || nombre.isBlank()) {
            throw new DatosInvalidosException("El nombre hay que ponerlo");
        }
    }

    //Evitar nombres duplicados
    //Género a excluir mientras se comprueba
    public void validacionDuplicado(String nombre, Long idExcluido) {

        boolean existe;

        if (idExcluido == null) {
            existe = generoRepository.existsByNombreIgnoreCase(nombre);
        } else {
            existe = generoRepository.existsByNombreIgnoreCaseAndIdNot(nombre, idExcluido);
        }

        if (existe) {
            throw new ConflictoException("El nombre ya existe");
        }
    }

    //Modificar un genero
    public GeneroDTO modificarGenero(Long id, GeneroCrearDTO generoCrearDTO) {

        Genero genero = buscarPorId(id);

        validacionNombre(generoCrearDTO.getNombre());
        validacionDuplicado(generoCrearDTO.getNombre(), id);

        genero.setNombre(generoCrearDTO.getNombre());
        genero.setDescripcion(generoCrearDTO.getDescripcion());

        genero = generoRepository.save(genero);

        return new GeneroDTO(genero.getId(), genero.getNombre(), genero.getDescripcion());
    }

    //Eliminar un genero
    public void eliminarGenero(Long id) {
        Genero genero = buscarPorId(id);

        if (videojuegoService.tieneVideojuegosAsociados(id)) {
            throw new ConflictoException("No se puede eliminar el género porque tiene videojuegos asociados");
        }

        generoRepository.delete(genero);
    }
}