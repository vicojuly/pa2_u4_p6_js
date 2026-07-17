package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.LibroService;
import ec.edu.uce.domain.model.Libro;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

//la app web necesita una ruta para acceder a los reportes
@Path("/reportesLibro")
public class LibroResource {

    @Inject
    private LibroService libroService;

    //VERBOS HTTP: FUNCIONALIDADES QUE DETERMINA QUE TIPO DE ACCION VA A EJECUTARSE
    @GET
    //path y parámetro que ingresa entre {}
    @Path("/porId/{id}")
    public Libro buscarPorId(@PathParam("id") Integer id){
        return this.libroService.buscarPorId(id);
    }

    @GET
    @Path("/todos")
    public List<Libro> buscarTodos(){
        return this.libroService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Libro libro){
        this.libroService.guardar(libro);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Libro libro, @PathParam("id") Integer id){
        this.libroService.actualizar(id, libro);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.libroService.eliminar(id);
    }


    
}
