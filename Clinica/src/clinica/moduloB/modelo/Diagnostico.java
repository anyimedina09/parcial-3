package clinica.moduloB.modelo;

/** Registro de un diagnostico medico. */
public class Diagnostico {

    private String fecha;
    private String diagnostico;
    private String medicamento;
    private String medico;

    /**
     * @param fecha       fecha del diagnostico
     * @param diagnostico descripcion
     * @param medicamento medicamento recetado
     * @param medico      medico responsable
     */
    public Diagnostico(String fecha, String diagnostico, String medicamento, String medico) {
        this.fecha = fecha;
        this.diagnostico = diagnostico;
        this.medicamento = medicamento;
        this.medico = medico;
    }

    public String getFecha()       { return fecha; }
    public String getDiagnostico() { return diagnostico; }
    public String getMedicamento() { return medicamento; }
    public String getMedico()      { return medico; }

    /** Imprime los datos del diagnostico. */
    public void mostrar() {
        System.out.println("  Fecha:       " + fecha);
        System.out.println("  Diagnostico: " + diagnostico);
        System.out.println("  Medicamento: " + medicamento);
        System.out.println("  Medico:      " + medico);
    }
}
