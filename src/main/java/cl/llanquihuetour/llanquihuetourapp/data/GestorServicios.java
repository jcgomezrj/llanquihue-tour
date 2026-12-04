package cl.llanquihuetour.llanquihuetourapp.data;

import cl.llanquihuetour.llanquihuetourapp.model.ExcursionCultural;
import cl.llanquihuetour.llanquihuetourapp.model.PaseoLacustre;
import cl.llanquihuetour.llanquihuetourapp.model.RutaGastronomica;
import cl.llanquihuetour.llanquihuetourapp.model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

/**
 * Permite crear servicios de muestra.
 */
public class GestorServicios {

    List<ServicioTuristico> listaServicios = new ArrayList<>();

    /**
     * Crea objetos de las subclases de ServicioTuristico y los inserta en una lista con upcasting.
     * @throws IllegalArgumentException En caso de que un constructor rechace un argumento.
     */
    public void listarSubClases() throws IllegalArgumentException {

        // Si ya tiene elementos, salir.
        if (!listaServicios.isEmpty()) {
            return;
        }

        // Agregar objetos a la lista.
        listaServicios.add(new PaseoLacustre(
                        "Lago Tinguiririca", 3, "velero"));
        listaServicios.add(new PaseoLacustre(
                "Lago Ranco", 4, "lancha"));
        listaServicios.add(new ExcursionCultural(
                "Puerto de Talcahuano", 2, "Monitor Huáscar"));
        listaServicios.add(new ExcursionCultural(
                "Edificios Históricos", 3, "Iglesia de San Agustín"));
        listaServicios.add(new RutaGastronomica(
                "La Ruta Del Completo", 4, 3));
        listaServicios.add(new RutaGastronomica(
                "Comida Japonesa-Peruana", 3, 4));
    }

    /**
     * Recorre la lista de servicios y muestra cada elemento usando mostrarInformacion().
     * Se incluye información adicional con fines de aprendizaje.
     * @throws IllegalArgumentException En caso
     */
    public void mostrarSubClases() throws IllegalArgumentException {

        // Si la lista está vacía, llenarla.
        if  (listaServicios.isEmpty()) {
            listarSubClases();
        }

        // Mostrar cada elemento de la lista usando referencia de la clase padre.
        String clase = "";
        boolean esSubClase = false;
        for (ServicioTuristico servicio : listaServicios) {
            clase = servicio.getClass().getSimpleName();
            if (servicio instanceof ServicioTuristico) {
                esSubClase = true;
            }
            System.out.println(
                    "Clase " + clase + (esSubClase ? ", instancia de ServicioTuristico." : "."));
            servicio.mostrarInformacion();
            System.out.println();
        }
    }

    /**
     * Crea objetos de prueba de subclases y los muestra por pantalla usando toString().
     */
    public void demostracionObjetos() throws IllegalArgumentException {
        PaseoLacustre paseoLacustre1 = new PaseoLacustre(
                "Lago Ranco",
                5,
                "velero");
        PaseoLacustre paseoLacustre2 = new PaseoLacustre(
                "Lago de Todos Los Santos",
                4,
                "catamarán");
        ExcursionCultural excursionCultural1 = new ExcursionCultural(
                "Centro Histórico de Santiago",
                5,
                "Palacio de La Moneda");
        ExcursionCultural excursionCultural2 = new ExcursionCultural(
                "Puerto de Valparaíso",
                7,
                "Batería Esmeralda");
        RutaGastronomica rutaGastronomica1 = new RutaGastronomica(
                "La Ruta del Sushi",
                5,
                3);
        RutaGastronomica rutaGastronomica2 = new RutaGastronomica(
                "La Ruta de la Hamburguesa",
                4,
                3);
        System.out.println(paseoLacustre1.toString());
        System.out.println(paseoLacustre2.toString());
        System.out.println(excursionCultural1.toString());
        System.out.println(excursionCultural2.toString());
        System.out.println(rutaGastronomica1.toString());
        System.out.println(rutaGastronomica2.toString());
    }
}