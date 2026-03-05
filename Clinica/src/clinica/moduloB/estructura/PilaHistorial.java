package clinica.moduloB.estructura;

import clinica.moduloB.modelo.Diagnostico;
import clinica.moduloB.nodos.NodoDiagnostico;

/**
 * Pila LIFO para el historial clinico de un paciente.
 *
 * Se usa pila y no cola porque el medico siempre necesita ver
 * el diagnostico mas reciente primero. Con la pila esta en el
 * tope y se accede en O(1), sin recorrer todo el historial.
 */
public class PilaHistorial {

    private NodoDiagnostico tope;
    private int tamanio;

    public PilaHistorial() {
        tope = null;
        tamanio = 0;
    }

    /**
     * Agrega un diagnostico al tope.
     * @param d diagnostico a agregar
     */
    public void push(Diagnostico d) {
        NodoDiagnostico nuevo = new NodoDiagnostico(d);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamanio++;
    }

    /**
     * Saca y retorna el diagnostico mas reciente.
     * @return diagnostico del tope, null si esta vacia
     */
    public Diagnostico pop() {
        if (isEmpty()) { System.out.println("Historial vacio."); return null; }
        Diagnostico reciente = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return reciente;
    }

    /**
     * Consulta el mas reciente sin sacarlo.
     * @return diagnostico del tope
     */
    public Diagnostico peek() {
        if (isEmpty()) { System.out.println("Historial vacio."); return null; }
        return tope.dato;
    }

    /** @return true si no hay diagnosticos */
    public boolean isEmpty() { return tope == null; }

    /** @return numero de diagnosticos */
    public int tamanio() { return tamanio; }

    /** Muestra el historial del mas reciente al mas antiguo. */
    public void mostrarHistorial() {
        if (isEmpty()) { System.out.println("Historial vacio."); return; }
        System.out.println("=== HISTORIAL (" + tamanio + " diagnosticos) ===");
        NodoDiagnostico actual = tope;
        int num = 1;
        while (actual != null) {
            System.out.println("-- #" + num + " --");
            actual.dato.mostrar();
            actual = actual.siguiente;
            num++;
        }
        System.out.println("=========================================");
    }
}
