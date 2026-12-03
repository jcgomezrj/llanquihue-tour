package cl.llanquihuetour.llanquihuetourapp.data;

import cl.llanquihuetour.llanquihuetourapp.model.ExcursionCultural;
import cl.llanquihuetour.llanquihuetourapp.model.PaseoLacustre;
import cl.llanquihuetour.llanquihuetourapp.model.RutaGastronomica;

/**
 * Permite crear servicios de muestra.
 */
public class GestorServicios {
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