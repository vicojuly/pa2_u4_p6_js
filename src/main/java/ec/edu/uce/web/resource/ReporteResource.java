package ec.edu.uce.web.resource;

import java.util.List;

import ec.edu.uce.application.service.ReporteService;
import ec.edu.uce.domain.model.Reporte;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

//la app web necesita una ruta para acceder a los reportes
@Path("/reportes")
public class ReporteResource {

    @Inject
    private ReporteService reporteService;

    //VERBOS HTTP: FUNCIONALIDADES QUE DETERMINA QUE TIPO DE ACCION VA A EJECUTARSE
    @GET
    //path y parámetro que ingresa entre {}
    @Path("/porId/{id}")
    public Reporte buscarPorId(@PathParam("id") Integer id){
        return this.reporteService.buscarPorId(id);
    }

    @GET
    @Path("/todos")
    public List<Reporte> buscarTodos(){
        return this.reporteService.buscarTodos();
    }

    @Path("/guardar")
    @POST
    public void guardar(Reporte reporte){
        this.reporteService.guardar(reporte);
    }

    @Path("/actualizar/{id}")
    @PUT
    public void actualizar(Reporte reporte, @PathParam("id") Integer id){
        this.reporteService.actualizar(id, reporte);
    }

    @Path("/eliminar/{id}")
    @DELETE
    public void eliminar(@PathParam("id") Integer id){
        this.reporteService.eliminar(id);
    }


    
}
