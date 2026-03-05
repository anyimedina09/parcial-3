package clinica.moduloB.nodos;

import clinica.moduloB.modelo.Diagnostico;

/** Nodo de la pila del historial. */
public class NodoDiagnostico {

    public Diagnostico dato;
    public NodoDiagnostico siguiente;

    public NodoDiagnostico(Diagnostico dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
