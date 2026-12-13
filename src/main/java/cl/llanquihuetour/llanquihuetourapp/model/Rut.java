package cl.llanquihuetour.llanquihuetourapp.model;

/**
 * Representa un RUT chileno.
 */
public class Rut {

    private int cuerpo;
    private char verificador;

    public Rut(int cuerpo, char verificador) {
        verificaRut(cuerpo, verificador, "RUT");
        this.cuerpo = cuerpo;
        this.verificador = verificador;
    }

    public int getCuerpo() {
        return cuerpo;
    }

    public char getVerificador() {
        return verificador;
    }

    public String getFormateado() {
        return String.format("%,d-%c",  cuerpo, verificador);
    }

    public void setCuerpo(int cuerpo) {
        verificaRut(cuerpo, verificador, "RUT");
        this.cuerpo = cuerpo;
    }

    public void setVerificador(char verificador) {
        verificaRut(cuerpo, verificador, "RUT");
        this.verificador = verificador;
    }

    /**
     * Verifica un RUT chileno.
     * @param cuerpo Número anterior al guión.
     * @param verificador Dígito o letra K posterior al guión.
     * @param nombreCampo Nombre del campo a verificar para informar al usuario.
     * @throws IllegalArgumentException En caso de que la validación no pase.
     */
    public static void verificaRut(int cuerpo, char verificador, String nombreCampo) throws IllegalArgumentException {
        int acumulado = 0;
        int[] multiplicadores = {2, 3, 4, 5, 6, 7, 2, 3, 4, 5, 6, 7};
        char verificadorCalculado = ' ';

        // Iterar el cuerpo del RUT multiplicando cada dígito.
        for (int multiplicador : multiplicadores) {
            if (cuerpo > 0) {
                int digito = cuerpo % 10;
                acumulado += digito * multiplicador;
                cuerpo = cuerpo / 10;
            }
        }

        // Determinar verificador correcto.
        acumulado = 11 - (acumulado % 11);
        if (acumulado == 11) {
            verificadorCalculado = '0';
        } else if (acumulado == 10) {
            verificadorCalculado = 'K';
        } else {
            verificadorCalculado = (char) (acumulado + '0');
        }

        // Comparar chars verificadores
        if (Character.toLowerCase(verificador) != Character.toLowerCase(verificadorCalculado)) {
            throw new IllegalArgumentException("El campo '"+ nombreCampo + "' es inválido.");
        }
    }

    public static void verificaRut(Rut rut, String nombreCampo) throws IllegalArgumentException {
        verificaRut(rut.getCuerpo(), rut.getVerificador(), "RUT");
    }

    @Override
    public String toString() {
        return getFormateado();
    }
}