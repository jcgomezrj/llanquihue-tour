package cl.llanquihuetour.llanquihuetourapp.data;

/**
 * Datos relativos a cumplimiento legal laboral.
 */
public class Constantes {
    public static final int sueldoMinimo = 553_553;
    public static final int horasSemanalesMaximas = 42;
    public static final int horasSemanalesMinimas = 14;
    /**
     * Número entre 0 y 1 que indica qué porcentaje del sueldo mínimo es usado para calcular el honorario mínimo.
     */
    public static final double coeficienteExterno = 0.8;
    /**
     * Monto mínimo a pagar como bono por día trabajado a un colaborador externo.
     */
    public static final int bonoDiarioMinimo = 7_000;

    public static String getCoeficienteExternoFormateado() {
        return String.format("%.1f", coeficienteExterno);
    }

    public static String getBonoDiarioMinimoFormateado() {
        return String.format("$%,d", bonoDiarioMinimo);
    }
}