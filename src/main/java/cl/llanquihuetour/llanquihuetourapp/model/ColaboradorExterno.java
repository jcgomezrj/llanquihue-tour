package cl.llanquihuetour.llanquihuetourapp.model;

import cl.llanquihuetour.llanquihuetourapp.data.Constantes;

import java.time.LocalDate;

public class ColaboradorExterno extends RecursoHumano implements Registrable {
    private int honorariosPorHora;
    private int bonoPorDia;

    public ColaboradorExterno(String codigoInterno,
                              LocalDate fechaIngreso,
                              AreaEmpresa areaEncargada,
                              Rut rut,
                              String nombres,
                              String apellidos,
                              int honorariosPorHora,
                              int bonoPorDia) {
        super(codigoInterno, fechaIngreso, areaEncargada, rut, nombres, apellidos);
        validaHonorariosPorHora(honorariosPorHora);
        validaBonoPorDia(bonoPorDia);
        this.honorariosPorHora = honorariosPorHora;
        this.bonoPorDia = bonoPorDia;
    }

    public int getHonorariosPorHora() {
        return honorariosPorHora;
    }

    public String getHonorariosPorHoraFormateado() {
        return String.format("$%,d", honorariosPorHora);
    }

    public int getBonoPorDia() {
        return bonoPorDia;
    }

    public String getBonoPorDiaFormateado() {
        return  String.format("$%,d", bonoPorDia);
    }

    public void setHonorariosPorHora(int honorariosPorHora) {
        validaHonorariosPorHora(honorariosPorHora);
        this.honorariosPorHora = honorariosPorHora;
    }

    public void setBonoPorDia(int bonoPorDia) {
        validaBonoPorDia(bonoPorDia);
        this.bonoPorDia = bonoPorDia;
    }

    private void validaHonorariosPorHora(int honorariosPorHora) throws IllegalArgumentException {
        double minimoPorHora = (double) Constantes.sueldoMinimo / (Constantes.horasSemanalesMaximas * 4);
        double minimoExterno = minimoPorHora * Constantes.coeficienteExterno;
        if (honorariosPorHora < minimoExterno) {
            throw new IllegalArgumentException("Los honorarios por hora no pueden ser inferiores a " +
                    Constantes.getCoeficienteExternoFormateado() + " veces el sueldo mínimo por hora.");
        }
    }

    private void validaBonoPorDia(int bonoPorDia) throws IllegalArgumentException {
        if (bonoPorDia < Constantes.bonoDiarioMinimo) {
            throw new IllegalArgumentException("El bono diario no puede ser inferior a " + Constantes.getBonoDiarioMinimoFormateado() + ".");
        }
    }

    @Override
    public String mostrarResumen() {
        return "El Colaborador Externo " + getNombres() + " " + getApellidos() +
                ", RUT " + getRut().getFormateado() +
                ", código interno " + getCodigoInterno() +
                ", ingresado el día " + getFechaIngresoFormateada() +
                ", a cargo del área de " + getAreaEncargada() +
                ", tiene un valor de honorarios de " + getHonorariosPorHoraFormateado() +
                " con un bono diario de " + getBonoPorDiaFormateado() + ".";
    }
}
