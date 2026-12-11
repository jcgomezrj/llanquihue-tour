package cl.llanquihuetour.llanquihuetourapp.model;

public class PaseoLacustre extends ServicioTuristico {
    private TipoEmbarcacion tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, TipoEmbarcacion tipoEmbarcacion) {
        super(nombre, duracionHoras);
        validarTipoEmbarcacion(tipoEmbarcacion);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public TipoEmbarcacion getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(TipoEmbarcacion tipoEmbarcacion) {
        validarTipoEmbarcacion(tipoEmbarcacion);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    private void validarTipoEmbarcacion(TipoEmbarcacion tipoEmbarcacion) throws IllegalArgumentException {
        if (tipoEmbarcacion == null) {
            throw new IllegalArgumentException("El Tipo de Embarcación no es válido,");
        }
    }

    @Override
    public String getTipo() {
        return "Paseo Lacustre";
    }

    @Override
    public String toString() {
        return "** Paseo Lacustre: **\n" +
                "Nombre: " + super.getNombre() + "\n" +
                "Duración en horas: " + super.getDuracionHoras() + "\n" +
                "Tipo de Embarcación: " + tipoEmbarcacion + "\n";
    }

    @Override
    public void mostrarInformacion() {
        String info = "⚓️El Paseo Lacustre \"" + this.getNombre() +
                "\" tiene una duración de " + this.getDuracionHoras() +
                " horas y se realiza en una embarcación tipo \"" + getTipoEmbarcacion() + "\".";
        System.out.println(info);
    }
}