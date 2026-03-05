package clinica.moduloA.modelo;

/** Datos de un paciente de urgencias. */
public class Paciente {

    private String documento;
    private String nombre;
    private String fechaIngreso;
    private int triage;
    private String motivo;

    /**
     * @param documento    numero de documento
     * @param nombre       nombre completo
     * @param fechaIngreso fecha de ingreso
     * @param triage       nivel 1-5
     * @param motivo       motivo de consulta
     */
    public Paciente(String documento, String nombre, String fechaIngreso, int triage, String motivo) {
        this.documento = documento;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.triage = triage;
        this.motivo = motivo;
    }

    public String getDocumento()    { return documento; }
    public String getNombre()       { return nombre; }
    public String getFechaIngreso() { return fechaIngreso; }
    public int    getTriage()       { return triage; }
    public String getMotivo()       { return motivo; }

    /** Imprime los datos del paciente. */
    public void mostrar() {
        System.out.println("  Doc:    " + documento);
        System.out.println("  Nombre: " + nombre);
        System.out.println("  Fecha:  " + fechaIngreso);
        System.out.println("  Triage: " + triage);
        System.out.println("  Motivo: " + motivo);
    }
}