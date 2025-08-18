package com.alura.literalura.repository;

import com.alura.literalura.model.Autor;
import com.alura.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    Optional<Autor> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT DISTINCT a FROM Autor a WHERE a.anioNacimiento <= :anio AND (a.anioFallecimiento >= :anio OR a.anioFallecimiento IS NULL)")
    List<Autor> findAutoresVivosEnAnio(Integer anio);

    @Query("SELECT a FROM Autor a JOIN a.libros l WHERE l.idioma = :idioma")
    List<Autor> obtenerLibrosPorIdioma(String idioma);

}
