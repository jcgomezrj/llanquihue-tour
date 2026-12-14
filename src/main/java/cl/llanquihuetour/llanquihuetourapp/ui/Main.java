package cl.llanquihuetour.llanquihuetourapp.ui;

import cl.llanquihuetour.llanquihuetourapp.data.GestorDatos;
import cl.llanquihuetour.llanquihuetourapp.data.GestorServicios;
import cl.llanquihuetour.llanquihuetourapp.model.*;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Pruebas temporales
        try {
            GuiaTuristico guiaTuristico = new GuiaTuristico(
                    "código",
                    LocalDate.of(2026,10,2),
                    AreaEmpresa.OPERACIONES,
                    new Rut(16019943, '1'),
                    "Nombres",
                    "Apellidos",
                    554_000,
                    42);
            ColaboradorExterno colaboradorExterno = new ColaboradorExterno(
                    "DFG-123",
                    LocalDate.of(2025, 2, 19),
                    AreaEmpresa.ADMIN_FINANZAS,
                    new Rut(12345678, '5'),
                    "Pepito",
                    "De Las Mercedes",
                    5000,
                    10000);
            Vehiculo vehiculo = new Vehiculo(
                    "VC-12",
                    LocalDate.of(2025,5,27),
                    AreaEmpresa.OPERACIONES,
                    "vHRg64",
                    67_000);
            System.out.println(guiaTuristico.mostrarResumen());
            System.out.println(colaboradorExterno.mostrarResumen());
            System.out.println(vehiculo.mostrarResumen());
        } catch (IllegalArgumentException e) {
            System.err.println("Falló: " + e.getMessage());
        }

        // Declaraciones globales.
        GestorDatos gestorDatos = new GestorDatos();
        GestorServicios gestorServicios = new GestorServicios();
        Scanner sc = new Scanner(System.in);
        String entrada = "";
        int encontrados = 0;
        List<Tour> tours = new ArrayList<>();

        // Cargar lista desde el gestor de datos.
        final Path rutaArchivo = Path.of("src/main/resources/tours.txt");
        try {
            tours = gestorDatos.cargarTours(rutaArchivo);
        } catch (IOException e) {
            System.err.println("Error al intentar abrir el archivo " + rutaArchivo.toAbsolutePath());
        }

        // Interacción con el usuario.
        System.out.println("\n***** Bienvenidos/as a Llanquihue Tour App. ¿Qué deseas hacer hoy? *****\n");
        while (true) {
            System.out.println(
                    "1- Lo último: Paseos Lacustres, Excursiones Culturales y Rutas Gastronómicas; escribe \"nuevo\".");
            System.out.println(
                    "2- Para ver opciones anteriores de Servicios Turísticos, escribe \"servicios\".");
            System.out.println(
                    "3- Para buscar un tour por ciudad o país de destino, ingresa un término de búsqueda.");
            System.out.println(
                    "4- Para ver todos los tours, ingresa \"todos\".");
            System.out.println(
                    "5- Para salir del programa, escribe \"salir\".\n");
            System.out.print(">> ");
            entrada = sc.nextLine();
            if (entrada == null || entrada.isBlank()) {
                continue;
            }

            // Estandarizar la entrada para comparaciones.
            entrada = entrada.trim().toLowerCase();

            // Mostrar paseos lacustres, excursiones culturales y rutas gastronómicas.
            if (entrada.equals("nuevo")) {
                try {
                    gestorServicios.mostrarSubClases();
                } catch (IllegalArgumentException e) {
                    System.err.println("Error al instanciar clases: " + e.getMessage());
                }
                continue;
            }

            // Mostrar Servicios Turísticos antiguos.
            if (entrada.equals("servicios")) {
                try {
                    gestorServicios.demostracionObjetos();
                } catch (IllegalArgumentException e) {
                    System.err.println("Error al instanciar clases: " + e.getMessage());
                }
                continue;
            }

            // Salir del while en caso de "salir".
            if (entrada.equals("salir")) {
                break;
            }

            // Mostrar todos los tours.
            if (entrada.equals("todos")) {
                encontrados = 0;
                System.out.println("Mostrando todos los tours:\n");
                for (Tour tour : tours) {
                    encontrados++;
                    System.out.println("********** Tour N° " + encontrados + " **********\n");
                    System.out.println(tour);
                }
                continue;
            }

            // Búsqueda de tours por palabras clave.
            encontrados = 0;
            for (Tour tour : tours) {
                if (tour.getPaisDestino().toLowerCase().contains(entrada) || tour.getNombreTour().toLowerCase().contains(entrada)) {
                    encontrados++;
                    System.out.println("********** Tour encontrado número " + encontrados + " **********");
                    System.out.println(tour);
                }
            }
            if (encontrados == 0) {
                System.out.println("No se encontró ningún tour con ese término de búsqueda.\n");
            }
        }
        
        // Cerrar scanner
        sc.close();
    }
}