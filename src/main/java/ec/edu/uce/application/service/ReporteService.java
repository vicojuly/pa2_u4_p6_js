package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;


    public Reporte buscarPorId(Integer id){
        return this.reporteRepositoryImpl.findById(id);
    }

    public void guardar(Reporte reporte){
        this.reporteRepositoryImpl.persist(reporte);
    }

    public void actualizar(Integer id, Reporte reporte){
        Reporte nuevo = this.buscarPorId(id);
        if(nuevo != null){
            nuevo.setFecha(reporte.getFecha());
            nuevo.setNumero(reporte.getNumero());
            nuevo.setRuc(reporte.getRuc());
            nuevo.setTipoReporte(reporte.getTipoReporte());
        }
        //no hace falta el update
        //this.reporteRepositoryImpl.persist(nuevo);
    }

    public void eliminar(Integer id){
        Reporte reporte = this.buscarPorId(id);
        this.reporteRepositoryImpl.delete(reporte);
    }

    public List<Reporte> buscarTodos(){
        return (List) this.reporteRepositoryImpl.findAll();
    }

}
