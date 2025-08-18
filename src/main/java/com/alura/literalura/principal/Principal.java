package com.alura.literalura.principal;

import com.alura.literalura.model.*;
import com.alura.literalura.repository.AutorRepository;
import com.alura.literalura.service.ConsumirAPI;
import com.alura.literalura.service.ConvertirDatos;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private ConsumirAPI consumirAPI = new ConsumirAPI();
    private ConvertirDatos convertirDatos = new ConvertirDatos();
    private final String URL_API = "https://gutendex.com/books/";
    private Scanner sc = new Scanner(System.in);
    private AutorRepository autorRepositorio;
    private List<Autor> listaDeAutores;
    private String menuOpciones = """
                    1 - Buscar libro por titulo 
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    Elige una opción:""";

    public Principal(AutorRepository autorRepository) {
        this.autorRepositorio = autorRepository;
    }

    public void menu() {
        byte opcion;
        do {
            while (true) {
                System.out.println(menuOpciones);
                try {
                    opcion = sc.nextByte();
                    sc.nextLine();
                    if (opcion >= 0 && opcion <= 5) {
                        break;
                    } else {
                        System.out.println("Opción no válida, por favor intente de nuevo.");
                    }
                } catch (Exception e) {
                    System.out.println("Opción no válida, por favor intente de nuevo.");
                    sc.next();
                }
            }

            if (opcion == 0) {
                System.out.println("Aplicación finalizada.");
                sc.close();
                return;
            }

            switch (opcion) {
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEnUnDeterminadoAnio();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
            }
        } while (true);
    }

    private void buscarLibroPorTitulo() {
        System.out.println("------------BUSCAR LIBRO------------");
        System.out.println("Ingrese el nombre del titulo a buscar:");
        String nombreLibro = sc.nextLine().strip();
        var json = consumirAPI.obtenerDatos(URL_API+"?search="+ nombreLibro.replace(" ", "+"));
        var datosResultadosBusqueda = convertirDatos.obtenerDatos(json, Dato.class);
        Optional<DatosLibro> listaLibrosEncontrados = datosResultadosBusqueda
                .listaLibros()
                .stream()
                .filter(libro -> libro.titulo().toLowerCase().contains(nombreLibro.toLowerCase()))
                .findFirst();
        if(listaLibrosEncontrados.isPresent()) {
            DatosLibro libroEncontrado = listaLibrosEncontrados.get();
            String idioma = libroEncontrado.idioma().getFirst();
            DatosAutor autorEncontrado = libroEncontrado.autores().getFirst();
            System.out.println("----------- LIBRO ENCONTRADO ------------\n"
                    + "Titulo: "+ libroEncontrado.titulo()
                    +"\nAutor: "+ autorEncontrado.nombre()
                    +"\nIdioma: "+ idioma
                    +"\nNumero de descargas: "+ libroEncontrado.cantidadDescargas()
                    +"\n-----------------------------------------\n");
            Optional<Autor> autorExistente = autorRepositorio.findByNombreContainingIgnoreCase(autorEncontrado.nombre());

            Autor autor = null;
            if(autorExistente.isPresent()) {
                autor = autorExistente.get();
                boolean libroExiste = autor.getLibros().stream()
                        .anyMatch(l -> l.getTitulo().equalsIgnoreCase(libroEncontrado.titulo()));

                if(libroExiste) {
                    System.out.println("El libro ya existe en la base de datos.");
                    return;
                }
            } else {
                autor = new Autor(autorEncontrado);
            }

            Libro libro = new Libro(libroEncontrado);
            libro.setIdioma(idioma);
            libro.setAutor(autor);
            autor.getLibros().add(libro);

            autorRepositorio.save(autor);

        } else {
            System.out.println("No se encontró el libro.");
        }

    }

    private void listarLibrosRegistrados() {
        listaDeAutores = autorRepositorio.findAll();
        if (listaDeAutores.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }
        listaDeAutores.forEach(autor -> {
            autor.getLibros().forEach(libro -> {
                System.out.println("----------------- LIBRO ------------------");
                System.out.println("    Título: " + libro.getTitulo());
                System.out.println("    Autor: " + autor.getNombre());
                System.out.println("    Idioma: " + libro.getIdioma());
                System.out.println("    Numero de Descargas: " + libro.getCantidadDescargas());
                System.out.println("-------------------------------------------\n");
            });
        });
    }

    private void listarAutoresRegistrados() {
        List<Autor> autores = autorRepositorio.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        autores.forEach(autor -> {
            System.out.println("\n----------------- AUTOR ------------------");
            System.out.println("Nombre: " + autor.getNombre());
            System.out.println("Año nacimiento: " + autor.getAnioNacimiento());
            System.out.println("Año fallecimiento: " + autor.getAnioFallecimiento());

            // Obtener la lista de libros del autor
            List<Libro> libros = autor.getLibros();

            if (libros == null || libros.isEmpty()) {
                System.out.println("Libros: []");
            } else {
                // Crear cadena con los títulos de los libros
                String listaLibros = libros.stream()
                        .map(Libro::getTitulo)
                        .collect(Collectors.joining(", "));

                System.out.println("Libros: [" + listaLibros + "]");
            }

            System.out.println("-------------------------------------------");
        });
    }

    private void listarAutoresVivosEnUnDeterminadoAnio() {
        int anio;
        do {
            System.out.println("Ingrese un determinador año:");
            try {
                anio = sc.nextInt();
                if (anio > 0) {
                    break;
                } else {
                    System.out.println("Error al ingresar un año.");
                }
            } catch (Exception e) {
                System.out.println("Error al ingresar un año.");
                sc.next();
            }
        } while (true);

        List<Autor> autoresVivosEnUnDeterminadoAnio = autorRepositorio.findAutoresVivosEnAnio(anio);

        if(autoresVivosEnUnDeterminadoAnio.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            autoresVivosEnUnDeterminadoAnio.forEach(autor -> {
                System.out.println("\n----------------- AUTOR ------------------");
                System.out.println("Nombre: " + autor.getNombre());
                System.out.println("Año nacimiento: " + autor.getAnioNacimiento());
                System.out.println("Año fallecimiento: " + autor.getAnioFallecimiento());

                // Obtener la lista de libros del autor
                List<Libro> libros = autor.getLibros();

                if (libros == null || libros.isEmpty()) {
                    System.out.println("Libros: []");
                } else {
                    // Crear cadena con los títulos de los libros
                    String listaLibros = libros.stream()
                            .map(Libro::getTitulo)
                            .collect(Collectors.joining(", "));

                    System.out.println("Libros: [" + listaLibros + "]");
                }

                System.out.println("-------------------------------------------");
            });
        }

    }

    private void listarLibrosPorIdioma() {
        String menuOpcionesIdioma = """
                    1 - Español 
                    2 - Inglés
                    3 - Francés
                    4 - Portugués
                    Ingrese una opción:""";
        byte idioma;
        String idiomaABuscar ="";
        do {
            System.out.println(menuOpcionesIdioma);
            try {
                idioma = sc.nextByte();
                if (idioma > 0 && idioma <= 4) {
                    break;
                } else {
                    System.out.println("Ingrese una opcion correcta.");
                }
            } catch (Exception e) {
                System.out.println("Ingrese una opcion correcta.");
                sc.next();
            }
        } while (true);
        System.out.println("----------------------------");
        switch (idioma) {
            case 1:
                idiomaABuscar = "es";
                break;
            case 2:
                idiomaABuscar = "en";
                break;
            case 3:
                idiomaABuscar = "fr";
                break;
            case 4:
                idiomaABuscar = "pt";
                break;
        }

        List<Autor> autoresPorIdiomaDelLibro = autorRepositorio.obtenerLibrosPorIdioma(idiomaABuscar);

        if (autoresPorIdiomaDelLibro.isEmpty()) {
            System.out.println("No hay libros con ese idioma.");
            return;
        }
        autoresPorIdiomaDelLibro.forEach(autor -> {
            autor.getLibros().forEach(libro -> {
                System.out.println("----------------- LIBRO ------------------");
                System.out.println("    Título: " + libro.getTitulo());
                System.out.println("    Autor: " + autor.getNombre());
                System.out.println("    Idioma: " + libro.getIdioma());
                System.out.println("    Numero de Descargas: " + libro.getCantidadDescargas());
                System.out.println("-------------------------------------------\n");
            });
        });
    }

}
