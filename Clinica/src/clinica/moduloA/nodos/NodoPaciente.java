package clinica.moduloA.nodos;

import clinica.moduloA.modelo.Paciente;

/** Nodo de la lista enlazada para la cola. */
public class NodoPaciente {

    public Paciente dato;
    public NodoPaciente siguiente;

    public NodoPaciente(Paciente dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
