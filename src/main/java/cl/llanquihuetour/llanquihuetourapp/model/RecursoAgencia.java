package cl.llanquihuetour.llanquihuetourapp.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Representa un recurso de la agencia, pudiendo ser humano o material.
 */
public abstract class RecursoAgencia {
    private String codigoInterno;
    private LocalDate fechaIngreso;
    private AreaEmpresa AreaEncargada;

    public RecursoAgencia(String codigoInterno, LocalDate fechaIngreso, AreaEmpresa areaEncargada) {
        validarCodigoInterno(codigoInterno);
        validarFechaIngreso(fechaIngreso);
        validarAreaEmpresa(areaEncargada);

        this.codigoInterno = codigoInterno;
        this.fechaIngreso = fechaIngreso;
        AreaEncargada = areaEncargada;
    }

    public String getCodigoInterno() {
        return codigoInterno;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public String getFechaIngresoFormateada() {
        Locale cl = Locale.of("es", "CL");
        DateTimeFormatter fechaLarga = DateTimeFormatter.ofPattern("d 'de' MMMM 'de' yyyy", cl);
        return fechaIngreso.format(fechaLarga);
    }

    public AreaEmpresa getAreaEncargada() {
        return AreaEncargada;
    }

    public void setCodigoInterno(String codigoInterno) {
        validarCodigoInterno(codigoInterno);
        this.codigoInterno = codigoInterno;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        validarFechaIngreso(fechaIngreso);
        this.fechaIngreso = fechaIngreso;
    }

    public void setAreaEncargada(AreaEmpresa areaEncargada) {
        validarAreaEmpresa(areaEncargada);
        AreaEncargada = areaEncargada;
    }

    private void validarCodigoInterno(String codigoInterno) throws IllegalArgumentException {
        if (codigoInterno == null || codigoInterno.isBlank()) {
            throw new IllegalArgumentException("El código interno no puede estar vacío ni ser nulo.");
        }
    }

    private void validarFechaIngreso(LocalDate fechaIngreso) throws IllegalArgumentException {
        LocalDate hoy = LocalDate.now();
        if (fechaIngreso.isAfter(hoy)) {
            throw new IllegalArgumentException("La fecha de ingreso no puede ser posterior al día de hoy.");
        }
    }

    private void validarAreaEmpresa(AreaEmpresa areaEmpresa) throws IllegalArgumentException {
        if (areaEmpresa == null) {
            throw new IllegalArgumentException("El área de la empresa no puede ser nula.");
        }
    }
}