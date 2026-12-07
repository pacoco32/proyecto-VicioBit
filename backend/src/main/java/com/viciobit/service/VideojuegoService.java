package com.viciobit.service;

import com.viciobit.dto.StockDto;
import com.viciobit.dto.VideojuegoCrearDto;
import com.viciobit.dto.VideojuegoDetalleDto;
import com.viciobit.dto.VideojuegoResumenDto;
import com.viciobit.dto.VideojuegoFiltroDTO;
import com.viciobit.exception.ConflictoException;
import com.viciobit.exception.DatosInvalidosException;
import com.viciobit.exception.RecursoNotFoundException;
import com.viciobit.model.Direccion;
import com.viciobit.model.Genero;
import com.viciobit.model.OrdenVideojuego;
import com.viciobit.model.Videojuego;
import com.viciobit.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    private GeneroService generoService;

    //En la V1 almacenábamos los videojuegos en una lista en memoria.
    //Ahora utilizamos el repositorio para acceder a la base de datos.
    @Autowired
    private VideojuegoRepository videojuegoRepository;

    //Eliminamos siguienteId porque ahora JPA genera los identificadores
    //automáticamente mediante GenerationType.IDENTITY.

    //Eliminamos la carga de datos de ejemplo del constructor,
    //ya que ahora los datos se almacenarán de forma persistente en MariaDB.

    // consultas públicas

    //Utilizamos @Transactional para mantener abierta la transacción
    //mientras accedemos al género del videojuego, cuya relación es LAZY.
    @Transactional
    public VideojuegoDetalleDto obtenerActivo(Long id) {
        Videojuego videojuego = buscarPorId(id);

        if (!videojuego.isActivo()) {
            throw new RecursoNotFoundException("No existe el videojuego " + id);
        }

        return aDetalle(videojuego);
    }

    //Mantenemos la transacción durante la conversión a DTO
    //para poder acceder a los datos del género.
    @Transactional
    public List<VideojuegoResumenDto> listarDestacados() {

        List<VideojuegoResumenDto> resultado = new ArrayList<>();

        //Ya no recorremos todos los videojuegos para comprobar
        //si están activos y destacados, lo hace la consulta del repositorio.
        for (Videojuego videojuego : videojuegoRepository.findByActivoTrueAndDestacadoTrue()) {
            resultado.add(aResumen(videojuego));
        }

        return resultado;
    }

    // administración

    //Mantenemos la transacción para acceder a las relaciones LAZY
    //durante la conversión de los videojuegos a DTO.
    @Transactional
    public List<VideojuegoDetalleDto> listarTodos() {

        List<VideojuegoDetalleDto> resultado = new ArrayList<>();

        //findAll obtiene todos los videojuegos de la base de datos.
        for (Videojuego videojuego : videojuegoRepository.findAll()) {
            resultado.add(aDetalle(videojuego));
        }

        return resultado;
    }

    //Agrupamos la comprobación del género, del SKU
    //y la creación del videojuego dentro de una misma transacción.
    @Transactional
    public VideojuegoDetalleDto crear(VideojuegoCrearDto entrada) {

        validar(entrada);

        Genero genero = buscarGenero(entrada.getGeneroId());

        String sku = entrada.getSku().trim().toUpperCase();

        comprobarSkuLibre(sku, null);

        Videojuego videojuego = new Videojuego();

        //Ya no asignamos el id manualmente, lo genera JPA.
        videojuego.setActivo(true);
        videojuego.setFechaAlta(LocalDate.now());

        rellenar(videojuego, entrada, sku, genero);

        //Sustituimos videojuegos.add() por save()
        //para guardar el videojuego en la base de datos.
        videojuego = videojuegoRepository.save(videojuego);

        return aDetalle(videojuego);
    }

    //Utilizamos una transacción porque primero consultamos
    //el videojuego y después modificamos sus datos.
    @Transactional
    public VideojuegoDetalleDto modificar(Long id, VideojuegoCrearDto entrada) {

        Videojuego videojuego = buscarPorId(id);

        validar(entrada);

        Genero genero = buscarGenero(entrada.getGeneroId());

        String sku = entrada.getSku().trim().toUpperCase();

        comprobarSkuLibre(sku, id);

        rellenar(videojuego, entrada, sku, genero);

        //Guardamos los cambios realizados en la base de datos.
        videojuegoRepository.save(videojuego);

        return aDetalle(videojuego);
    }

    // no se borra, se marca como retirado
    //Utilizamos una transacción porque consultamos y modificamos
    //el estado del videojuego.
    @Transactional
    public void retirar(Long id) {

        Videojuego videojuego = buscarPorId(id);

        videojuego.setActivo(false);

        videojuegoRepository.save(videojuego);
    }

    //Consultamos el videojuego y modificamos su estado
    //dentro de una misma transacción.
    @Transactional
    public VideojuegoDetalleDto reactivar(Long id) {

        Videojuego videojuego = buscarPorId(id);

        videojuego.setActivo(true);

        videojuegoRepository.save(videojuego);

        return aDetalle(videojuego);
    }

    // cantidad positiva suma, negativa resta
    //Utilizamos una transacción porque el nuevo stock depende
    //del stock que hemos consultado anteriormente.
    @Transactional
    public VideojuegoDetalleDto cambiarStock(Long id, StockDto entrada) {

        Videojuego videojuego = buscarPorId(id);

        if (entrada.getCantidad() == null) {
            throw new DatosInvalidosException("Hay que indicar la cantidad");
        }

        int nuevoStock = videojuego.getStock() + entrada.getCantidad();

        if (nuevoStock < 0) {
            throw new ConflictoException("El stock no puede quedar en negativo");
        }

        videojuego.setStock(nuevoStock);

        //Guardamos el nuevo stock en la base de datos.
        videojuegoRepository.save(videojuego);

        return aDetalle(videojuego);
    }

    // usados por otros servicios

    //Sustituimos el recorrido de la lista por findById,
    //que busca directamente por el identificador en la base de datos.
    //Si no encuentra el videojuego, lanzamos nuestra excepción.
    public Videojuego buscarPorId(Long id) {

        return videojuegoRepository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException(
                        "No existe el videojuego " + id));
    }

    //Utilizamos una consulta derivada para obtener
    //únicamente los videojuegos activos.
    public List<Videojuego> listarActivos() {

        return videojuegoRepository.findByActivoTrue();
    }

    //FILTROS//

    //En la V1 realizábamos los filtros mediante streams,
    //recorriendo los videojuegos almacenados en memoria.
    //Ahora los filtros se aplican directamente en la base de datos
    //mediante la consulta JPQL de VideojuegoRepository.

    //Filtra videojuegos según los criterios recibidos
    private List<Videojuego> filtrarVideojuegos(VideojuegoFiltroDTO filtros) {

        //Validar rango de precios
        if (filtros.getPrecioMin() != null &&
                filtros.getPrecioMax() != null &&
                filtros.getPrecioMin().compareTo(filtros.getPrecioMax()) > 0) {

            throw new DatosInvalidosException(
                    "El precio mínimo no puede ser superior al máximo");
        }

        //Filtro por texto
        String q = filtros.getQ();

        //Si no se introduce ningún texto, no se aplica este filtro.
        if (q == null || q.isBlank()) {
            q = null;
        } else {

            //Añadimos % al principio y al final para que LIKE
            //busque el texto en cualquier parte del nombre o descripción.
            q = "%" + q + "%";
        }

        //Eliminamos normalizarTexto() porque ahora la comparación
        //del texto se realiza en MariaDB.
        //La distinción de mayúsculas y tildes dependerá
        //del cotejamiento configurado en la base de datos.

        //Filtro por disponibilidad
        //Solo se aplica cuando soloDisponibles es true.
        //Si es false o null, no se filtra por stock.
        boolean soloDisponibles = Boolean.TRUE.equals(
                filtros.getSoloDisponibles());

        //ORDENACIÓN//

        //En la V1 teníamos los métodos ordenar() y comparar(),
        //que realizaban la ordenación mediante el método de la burbuja.
        //Los eliminamos porque ahora la ordenación se realiza
        //directamente en la base de datos mediante ORDER BY.

        //Recogemos el criterio de ordenación recibido desde el DTO.
        OrdenVideojuego orden = filtros.getOrden();

        //Si no se indica ningún criterio,
        //ordenamos por nombre de forma predeterminada.
        if (orden == null) {
            orden = OrdenVideojuego.NOMBRE;
        }

        //Recogemos la dirección de la ordenación (ASC o DESC).
        Direccion direccion = filtros.getDireccion();

        //Si no se indica ninguna dirección,
        //utilizamos el orden ascendente.
        if (direccion == null) {
            direccion = Direccion.ASC;
        }

        //Pasamos todos los filtros y los enumerados al repositorio.
        //La consulta JPQL utiliza CASE WHEN dentro de ORDER BY
        //para aplicar el criterio y la dirección seleccionados.
        return videojuegoRepository.filtrarVideojuegos(
                filtros.getGeneroId(),
                q,
                filtros.getPrecioMin(),
                filtros.getPrecioMax(),
                soloDisponibles,
                filtros.getPlataforma(),
                orden.name(),
                direccion.name()
        );
    }

    //Mantenemos la conversión a DTO dentro del servicio,
    //para no devolver directamente las entidades al controlador.
    public VideojuegoResumenDto aResumen(Videojuego videojuego) {

        VideojuegoResumenDto dto = new VideojuegoResumenDto();

        dto.setId(videojuego.getId());
        dto.setNombre(videojuego.getNombre());
        dto.setPrecio(videojuego.getPrecio());
        dto.setImagenUrl(videojuego.getImagenUrl());
        dto.setGeneroNombre(videojuego.getGenero().getNombre());
        dto.setPlataforma(videojuego.getPlataforma());
        dto.setDisponible(videojuego.getStock() > 0);

        return dto;
    }

    // auxiliares

    //Mantenemos de momento las validaciones de la V1.
    //Más adelante añadiremos las anotaciones de validación en los DTO.
    private void validar(VideojuegoCrearDto entrada) {

        if (entrada.getSku() == null || entrada.getSku().isBlank()) {
            throw new DatosInvalidosException("El SKU es obligatorio");
        }

        if (entrada.getNombre() == null || entrada.getNombre().isBlank()) {
            throw new DatosInvalidosException("El nombre es obligatorio");
        }

        if (entrada.getPrecio() == null ||
                entrada.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {

            throw new DatosInvalidosException("El precio debe ser mayor que 0");
        }

        if (entrada.getStock() == null || entrada.getStock() < 0) {
            throw new DatosInvalidosException("El stock no puede ser negativo");
        }

        if (entrada.getGeneroId() == null) {
            throw new DatosInvalidosException("El género es obligatorio");
        }

        if (entrada.getPlataforma() == null) {
            throw new DatosInvalidosException("La plataforma es obligatoria");
        }

        if (entrada.getPegi() == null || !pegiValido(entrada.getPegi())) {
            throw new DatosInvalidosException("El PEGI debe ser 3, 7, 12, 16 o 18");
        }
    }

    private boolean pegiValido(int pegi) {

        return pegi == 3 || pegi == 7 || pegi == 12 ||
                pegi == 16 || pegi == 18;
    }

    // género inexistente: 400
    private Genero buscarGenero(Long generoId) {

        try {
            return generoService.buscarPorId(generoId);
        } catch (RecursoNotFoundException e) {
            throw new DatosInvalidosException("El género indicado no existe");
        }
    }

    // idActual es null al crear
    private void comprobarSkuLibre(String sku, Long idActual) {

        //Ya no recorremos la lista para comprobar si existe el SKU.
        //Utilizamos una consulta derivada que no distingue mayúsculas.
        Videojuego videojuego = videojuegoRepository.findBySkuIgnoreCase(sku);

        //Si estamos modificando un videojuego, permitimos
        //que conserve su propio SKU.
        if (videojuego != null &&
                !videojuego.getId().equals(idActual)) {

            throw new ConflictoException(
                    "Ya existe un videojuego con el SKU " + sku);
        }
    }

    private void rellenar(Videojuego videojuego,
                          VideojuegoCrearDto entrada,
                          String sku,
                          Genero genero) {

        videojuego.setSku(sku);
        videojuego.setNombre(entrada.getNombre().trim());
        videojuego.setDescripcion(entrada.getDescripcion());
        videojuego.setPrecio(entrada.getPrecio());
        videojuego.setStock(entrada.getStock());
        videojuego.setImagenUrl(entrada.getImagenUrl());
        videojuego.setDestacado(entrada.isDestacado());
        videojuego.setGenero(genero);
        videojuego.setPlataforma(entrada.getPlataforma());
        videojuego.setPegi(entrada.getPegi());
    }

    //Listar videojuegos activos con stock bajo
    //Mantenemos la transacción durante la conversión a DTO
    //para poder acceder a los datos del género.
    @Transactional
    public List<VideojuegoDetalleDto> listarStockBajo(int umbral) {

        if (umbral < 0) {
            throw new DatosInvalidosException(
                    "El umbral no puede ser negativo");
        }

        List<VideojuegoDetalleDto> resultado = new ArrayList<>();

        //Sustituimos el recorrido y la comprobación del stock
        //por una consulta derivada que también ordena por stock.
        for (Videojuego videojuego :
                videojuegoRepository.findByActivoTrueAndStockLessThanEqualOrderByStockAsc(umbral)) {

            resultado.add(aDetalle(videojuego));
        }

        return resultado;
    }

    private VideojuegoDetalleDto aDetalle(Videojuego videojuego) {

        VideojuegoDetalleDto dto = new VideojuegoDetalleDto();

        dto.setId(videojuego.getId());
        dto.setSku(videojuego.getSku());
        dto.setNombre(videojuego.getNombre());
        dto.setDescripcion(videojuego.getDescripcion());
        dto.setPrecio(videojuego.getPrecio());
        dto.setStock(videojuego.getStock());
        dto.setImagenUrl(videojuego.getImagenUrl());
        dto.setActivo(videojuego.isActivo());
        dto.setDestacado(videojuego.isDestacado());
        dto.setFechaAlta(videojuego.getFechaAlta());
        dto.setGeneroId(videojuego.getGenero().getId());
        dto.setGeneroNombre(videojuego.getGenero().getNombre());
        dto.setPlataforma(videojuego.getPlataforma());
        dto.setPegi(videojuego.getPegi());

        return dto;
    }

    //Eliminamos los métodos cargarDatosDeEjemplo() y agregarEjemplo().
    //Los datos ya no se cargarán en una lista cada vez que arranque
    //la aplicación, sino que permanecerán guardados en MariaDB.

    // lo usa PedidoService al confirmar un pedido
    //Utilizamos una transacción porque consultamos el stock
    //y posteriormente lo modificamos.
    //Si PedidoService tiene una transacción, esta operación
    //formará parte de ella, permitiendo deshacer los cambios
    //si se produce un error durante la confirmación del pedido.
    @Transactional
    public void descontarStock(Long id, int cantidad) {

        Videojuego videojuego = buscarPorId(id);

        if (videojuego.getStock() < cantidad) {

            throw new ConflictoException(
                    "No hay stock suficiente de " + videojuego.getNombre());
        }

        videojuego.setStock(videojuego.getStock() - cantidad);

        videojuegoRepository.save(videojuego);
    }

    // lo usa PedidoService al cancelar un pedido
    //Utilizamos una transacción para consultar y reponer el stock.
    //Si existe una transacción en PedidoService, se integra en ella.
    @Transactional
    public void reponerStock(Long id, int cantidad) {

        Videojuego videojuego = buscarPorId(id);

        videojuego.setStock(videojuego.getStock() + cantidad);

        videojuegoRepository.save(videojuego);
    }

    //Comprueba si hay videojuegos asociados a un género
    public boolean tieneVideojuegosAsociados(Long generoId) {

        //Ya no recorremos todos los videojuegos.
        //La consulta derivada devuelve true si existe algún
        //videojuego asociado al género indicado.
        return videojuegoRepository.existsByGeneroId(generoId);
    }

    //Se encarga de coordinar el filtrado y la conversión.
    //Utiliza los filtros creados anteriormente.
    //Mantenemos la transacción durante la conversión a DTO
    //para poder acceder a la relación LAZY con Genero.
    @Transactional
    public List<VideojuegoResumenDto> listarFiltrados(VideojuegoFiltroDTO filtros) {

        List<Videojuego> videojuegosFiltrados = filtrarVideojuegos(filtros);

        List<VideojuegoResumenDto> resultado = new ArrayList<>();

        //Este recorrido únicamente convierte las entidades a DTO.
        //El filtrado y la ordenación ya se han realizado en MariaDB.
        for (Videojuego videojuego : videojuegosFiltrados) {

            resultado.add(aResumen(videojuego));
        }

        return resultado;
    }

    //Buscar un videojuego activo por su SKU
    //Mantenemos la transacción para acceder al género
    //durante la conversión a DTO.
    @Transactional
    public VideojuegoDetalleDto buscarPorSku(String sku) {

        //Utilizamos una consulta derivada que busca el SKU
        //sin distinguir mayúsculas y minúsculas.
        Videojuego videojuego = videojuegoRepository.findBySkuIgnoreCase(sku);

        if (videojuego == null || !videojuego.isActivo()) {

            throw new RecursoNotFoundException(
                    "No existe el videojuego con SKU " + sku);
        }

        return aDetalle(videojuego);
    }
}