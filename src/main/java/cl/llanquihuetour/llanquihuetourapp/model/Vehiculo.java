package cl.llanquihuetour.llanquihuetourapp.model;

import java.time.LocalDate;

/**
 * Representa un vehículo motorizado de la empresa.
 */
public class Vehiculo extends RecursoAgencia implements Registrable {
    private String patenteVehiculo;
    private int kilometrajeVehiculo;

    public Vehiculo(String codigoInterno,
                    LocalDate fechaIngreso,
                    AreaEmpresa areaEncargada,
                    String patenteVehiculo,
                    int kilometrajeVehiculo) {
        super(codigoInterno, fechaIngreso, areaEncargada);
        this.patenteVehiculo = validarPatenteVehiculo(patenteVehiculo);
        validarKilometrajeVehiculo(kilometrajeVehiculo);
        this.kilometrajeVehiculo = kilometrajeVehiculo;
    }

    public String getPatenteVehiculo() {
        return patenteVehiculo;
    }

    public int getKilometrajeVehiculo() {
        return kilometrajeVehiculo;
    }

    public void setPatenteVehiculo(String patenteVehiculo) {
        this.patenteVehiculo = validarPatenteVehiculo(patenteVehiculo);
    }

    public void setKilometrajeVehiculo(int kilometrajeVehiculo) {
        validarKilometrajeVehiculo(kilometrajeVehiculo);
        this.kilometrajeVehiculo = kilometrajeVehiculo;
    }

    private String validarPatenteVehiculo(String patenteVehiculo) throws IllegalArgumentException {
        if (patenteVehiculo == null || patenteVehiculo.isBlank()) {
            throw new IllegalArgumentException("La patente del vehículo no puede estar vacía ni ser nula.");
        }
        patenteVehiculo = patenteVehiculo.trim().toUpperCase();
        final String PATRON_PATENTE = "^(?:[A-Z]{2}\\d{3,4}|[A-Z]{4}\\d{2})$";
        if (!patenteVehiculo.matches(PATRON_PATENTE)) {
            throw new IllegalArgumentException(
                    "La patente vehicular debe coincidir con alguno de estos formatos: AB1234, ABC12 o ABCD12.");
        }
        return patenteVehiculo;
    }

    private void validarKilometrajeVehiculo(int kilometrajeVehiculo) throws IllegalArgumentException {
        if  (kilometrajeVehiculo < 0) {
            throw new IllegalArgumentException("El kilometraje del vehículo debe ser igual o mayor a cero.");
        }
    }

    @Override
    public String mostrarResumen() {
        return "El Vehículo código interno " + getCodigoInterno() +
                ", ingresado el día " + getFechaIngresoFormateada() +
                ", a cargo del área de " + getAreaEncargada() +
                ", tiene la patente " + getPatenteVehiculo() +
                " con un kilometraje de " + getKilometrajeVehiculo() + ".";
    }
}