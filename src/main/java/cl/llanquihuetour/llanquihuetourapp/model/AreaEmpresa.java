package cl.llanquihuetour.llanquihuetourapp.model;

/**
 * Enumera las áreas de la empresa.
 */
public enum AreaEmpresa {
    ADMIN_FINANZAS,
    RRHH,
    OPERACIONES,
    COMERCIAL,
    TECNOLOGIA;

    @Override
    public String toString() {
        return switch (this) {
            case ADMIN_FINANZAS -> "Gerencia de Administración y Finanzas";
            case RRHH -> "Gerencia de Recursos Humanos";
            case OPERACIONES -> "Gerencia de Operaciones";
            case COMERCIAL -> "Gerencia Comercial";
            case TECNOLOGIA -> "Gerencia de Tecnología";
        };
    }
}