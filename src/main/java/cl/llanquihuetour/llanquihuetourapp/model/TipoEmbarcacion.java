package cl.llanquihuetour.llanquihuetourapp.model;

public enum TipoEmbarcacion {
    LANCHA,
    VELERO,
    CATAMARAN,
    BOTE;

    @Override
    public String toString() {
        return switch (this) {
            case LANCHA -> "Lancha";
            case VELERO -> "Velero";
            case CATAMARAN -> "Catamarán";
            case BOTE -> "Bote";
        };
    }
}