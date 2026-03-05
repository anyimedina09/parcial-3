package clinica.moduloA.estructura;

import clinica.moduloA.modelo.Paciente;
import clinica.moduloA.nodos.NodoPaciente;

/**
 * Cola FIFO de pacientes usando lista enlazada.
 * Sin ArrayList ni LinkedList de Java.
 */
public class ColaPacientes {

    private NodoPaciente frente;
    private NodoPaciente ultimo;
    private int tamanio;

    public ColaPacientes() {
        frente = null;
        ultimo = null;
        tamanio = 0;
    }

    /**
     * Agrega un paciente al final.
     * Complejidad O(1): tenemos referencia directa al ultimo nodo.
     * @param p paciente a agregar
     */
    public void enqueue(Paciente p) {
        NodoPaciente nuevo = new NodoPaciente(p);
        if (isEmpty()) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamanio++;
    }

    /**
     * Saca y retorna el paciente del frente.
     * Complejidad O(1): solo movemos el puntero frente.
     * @return paciente atendido, null si la cola esta vacia
     */
    public Paciente dequeue() {
        if (isEmpty()) { System.out.println("Cola vacia."); return null; }
        Paciente atendido = frente.dato;
        frente = frente.siguiente;
        if (frente == null) ultimo = null;
        tamanio--;
        return atendido;
    }

    /**
     * Consulta el frente sin sacarlo.
     * @return paciente del frente
     */
    public Paciente peek() {
        if (isEmpty()) { System.out.println("Cola vacia."); return null; }
        return frente.dato;
    }

    /** @return true si no hay pacientes */
    public boolean isEmpty() { return frente == null; }

    /** @return numero de pacientes en espera */
    public int tamanio() { return tamanio; }

    /** Muestra todos los pacientes de la cola. */
    public void mostrarCola() {
        if (isEmpty()) { System.out.println("Cola vacia."); return; }
        System.out.println("=== COLA DE URGENCIAS (" + tamanio + " pacientes) ===");
        NodoPaciente actual = frente;
        int pos = 1;
        while (actual != null) {
            System.out.println("-- Turno #" + pos + " --");
            actual.dato.mostrar();
            actual = actual.siguiente;
            pos++;
        }
        System.out.println("======================================");
    }
}