package com.alura.literalura.principal;

import com.alura.literalura.service.ConsumirAPI;
import com.alura.literalura.service.ConvertirDatos;
import org.aspectj.weaver.patterns.ExactTypePattern;

import java.util.Comparator;
import java.util.Scanner;

public class Principal {
    private ConsumirAPI consumirAPI = new ConsumirAPI();
    private ConvertirDatos convertirDatos = new ConvertirDatos();
    private final String URL_API = "https://gutendex.com/books/";
    private Scanner sc = new Scanner(System.in);
    private String menuOpciones = """
                    1 - Buscar libro por titulo 
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    Elige una opción:""";

    public void menu() {
        byte opcion;
        do {
            while (true) {
                System.out.println(menuOpciones);
                try {
                    opcion = sc.nextByte();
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
        System.out.println("buscarLibroPorTitulo");
    }

    private void listarLibrosRegistrados() {
        System.out.println("listarLibrosRegistrados");
    }

    private void listarAutoresRegistrados() {
        System.out.println("listarAutoresRegistrados");
    }

    private void listarAutoresVivosEnUnDeterminadoAnio() {
        System.out.println("listarAutoresVivosEnUnDeterminadoAnio");
    }

    private void listarLibrosPorIdioma() {
        System.out.println("listarLibrosPorIdioma");
    }

}
