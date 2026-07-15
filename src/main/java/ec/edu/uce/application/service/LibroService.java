package ec.edu.uce.application.service;

import java.util.List;

import ec.edu.uce.domain.model.Libro;
import ec.edu.uce.domain.model.Reporte;
import ec.edu.uce.infraestructure.repository.LibroRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class LibroService {

    @Inject
    private LibroRepositoryImpl libroRepositoryImpl;

    public void guardar(Libro libro){
        this.libroRepositoryImpl.persist(libro);
    }

    public void actualizar(Integer id, Libro libro){
        Libro nuevo = new Libro();
        if(nuevo != null){
           nuevo.setAutor(libro.getAutor());
           nuevo.setISBN(libro.getISBN());
           nuevo.setTitulo(libro.getTitulo());
           nuevo.setUbicacionFisica(libro.getUbicacionFisica());
        }
        //no hace falta el update
        //this.reporteRepositoryImpl.persist(nuevo);
    }

    public void eliminar(Integer id){
        Libro libro = this.buscarPorId(id);
        this.libroRepositoryImpl.delete(libro);
    }

    public List<Reporte> buscarTodos(){
        return (List) this.libroRepositoryImpl.findAll();
    }

    public Libro buscarPorId(Integer id){
        return this.libroRepositoryImpl.findById(id);
    }

}
