package cl.llanquihuetour.llanquihuetourapp.model;

import java.time.LocalDate;

/**
 * Representa a una persona natural que trabaja para la empresa, sea interna o externa.
 */
public abstract class RecursoHumano extends RecursoAgencia {
    private Rut rut;
    private String nombres;
    private String apellidos;

    public RecursoHumano(String codigoInterno,
                         LocalDate fechaIngreso,
                         AreaEmpresa areaEncargada,
                         Rut rut,
                         String nombres,
                         String apellidos) {
        super(codigoInterno, fechaIngreso, areaEncargada);
        Rut.verificaRut(rut, "RUT");
        validaNombres(nombres);
        validaApellidos(apellidos);

        this.rut = rut;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public Rut getRut() {
        return rut;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setRut(Rut rut) {
        Rut.verificaRut(rut, "RUT");
        this.rut = rut;
    }

    public void setNombres(String nombres) {
        validaNombres(nombres);
        this.nombres = nombres;
    }

    public void setApellidos(String apellidos) {
        validaApellidos(apellidos);
        this.apellidos = apellidos;
    }

    private void validaNombres(String nombres) throws IllegalArgumentException {
        if (nombres == null || nombres.isBlank()) {
            throw new IllegalArgumentException("El campo Nombres no puede estar vacío ni ser nulo.");
        }
    }

    private void validaApellidos(String apellidos) throws IllegalArgumentException {
        if (apellidos == null || apellidos.isBlank()) {
            throw new IllegalArgumentException("El campo Apellidos no puede estar vacío ni ser nulo.");
        }
    }
}