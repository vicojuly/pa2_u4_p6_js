package ec.edu.uce.infraestructure.repository;


import ec.edu.uce.domain.model.Libro;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LibroRepositoryImpl implements PanacheRepositoryBase<Libro, Integer>{


}