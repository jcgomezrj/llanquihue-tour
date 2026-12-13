package cl.llanquihuetour.llanquihuetourapp.model;

import cl.llanquihuetour.llanquihuetourapp.data.Constantes;

import java.time.LocalDate;

/**
 * Representa un Guía Turístico de la empresa, trabajador dependiente con contrato.
 */
public class GuiaTuristico extends RecursoHumano implements Registrable {
    private int sueldoMensual;
    private int horasSemanales;

    public GuiaTuristico(String codigoInterno,
                         LocalDate fechaIngreso,
                         AreaEmpresa areaEncargada,
                         Rut rut,
                         String nombres,
                         String apellidos,
                         int sueldoMensual,
                         int horasSemanales) {
        super(codigoInterno, fechaIngreso, areaEncargada, rut, nombres, apellidos);
        validaSueldoProporcional(sueldoMensual, horasSemanales);
        this.sueldoMensual = sueldoMensual;
        this.horasSemanales = horasSemanales;
    }

    public int getSueldoMensual() {
        return sueldoMensual;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }

    public void setSueldoMensual(int sueldoMensual) {
        validaSueldoProporcional(sueldoMensual, horasSemanales);
        this.sueldoMensual = sueldoMensual;
    }

    public void setHorasSemanales(int horasSemanales) {
        validaSueldoProporcional(sueldoMensual, horasSemanales);
        this.horasSemanales = horasSemanales;
    }

    /**
     * Combina sueldo mensual con horas semanales para determinar si cumplen con el sueldo mínimo.
     * @param sueldoMensual Pago por un mes de trabajo.
     * @param horasSemanales Horas trabajadas por semana.
     * @throws IllegalArgumentException En caso de no cumplir con el sueldo mínimo.
     */
    private void validaSueldoProporcional(int sueldoMensual, int horasSemanales) throws IllegalArgumentException {
        double sueldoPorHora = sueldoMensual / horasSemanales;
        double sueldoMinimoPorHora = Constantes.sueldoMinimo / Constantes.horasSemanalesMaximas;
        if (sueldoPorHora < sueldoMinimoPorHora) {
            throw new IllegalArgumentException(
                    "El cálculo proporcional del sueldo mensual y las horas trabajadas deben superar el sueldo mínimo.");
        }
    }

    @Override
    public String mostrarResumen() {
        return "El Guía Turístico " + getNombres() + " " + getApellidos() +
                ", RUT " + getRut().getFormateado() +
                ", código interno " + getCodigoInterno() +
                ", ingresado el día " + getFechaIngresoFormateada() +
                ", a cargo del área de " + getAreaEncargada() +
                ", tiene un sueldo mensual de " + String.format("$%,d", getSueldoMensual()) +
                " con un contrato de " + getHorasSemanales() + " horas semanales.";
    }
}