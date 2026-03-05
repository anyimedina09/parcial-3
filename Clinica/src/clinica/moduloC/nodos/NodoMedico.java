package clinica.moduloC.nodos;

import clinica.moduloC.modelo.Medico;

/** Nodo del arbol BST. */
public class NodoMedico {

    public Medico dato;
    public NodoMedico izq; // codigos menores
    public NodoMedico der; // codigos mayores

    public NodoMedico(Medico dato) {
        this.dato = dato;
        this.izq = null;
        this.der = null;
    }
}
