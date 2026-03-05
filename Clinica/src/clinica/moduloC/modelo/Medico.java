package clinica.moduloC.modelo;

/** Datos de un medico de la clinica. */
public class Medico {

    private int codigo;
    private String nombre;
    private String especialidad;
    private String turno;
    private int pacientesAtendidos;

    /**
     * @param codigo             codigo unico (clave del BST)
     * @param nombre             nombre completo
     * @param especialidad       especialidad medica
     * @param turno              manana, tarde o noche
     * @param pacientesAtendidos total de pacientes atendidos
     */
    public Medico(int codigo, String nombre, String especialidad, String turno, int pacientesAtendidos) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.turno = turno;
        this.pacientesAtendidos = pacientesAtendidos;
    }

    public int    getCodigo()             { return codigo; }
    public String getNombre()             { return nombre; }
    public String getEspecialidad()       { return especialidad; }
    public String getTurno()              { return turno; }
    public int    getPacientesAtendidos() { return pacientesAtendidos; }

    /** Imprime los datos del medico. */
    public void mostrar() {
        System.out.println("  Codigo:       " + codigo);
        System.out.println("  Nombre:       " + nombre);
        System.out.println("  Especialidad: " + especialidad);
        System.out.println("  Turno:        " + turno);
        System.out.println("  Pacientes:    " + pacientesAtendidos);
    }
}
