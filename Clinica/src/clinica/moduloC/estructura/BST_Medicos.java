package clinica.moduloC.estructura;

import clinica.moduloC.modelo.Medico;
import clinica.moduloC.nodos.NodoMedico;


public class BST_Medicos {

    private NodoMedico raiz;

    public BST_Medicos() { raiz = null; }

    
    public void insertar(Medico m) {
        raiz = insertarRec(raiz, m);
    }

    private NodoMedico insertarRec(NodoMedico n, Medico m) {
        if (n == null) return new NodoMedico(m);
        if (m.getCodigo() < n.dato.getCodigo())
            n.izq = insertarRec(n.izq, m);
        else if (m.getCodigo() > n.dato.getCodigo())
            n.der = insertarRec(n.der, m);
        else
            System.out.println("Codigo " + m.getCodigo() + " ya existe.");
        return n;
    }

    public Medico buscar(int codigo) {
        return buscarRec(raiz, codigo);
    }

    private Medico buscarRec(NodoMedico n, int codigo) {
        if (n == null) return null;
        if (codigo == n.dato.getCodigo()) return n.dato;
        if (codigo < n.dato.getCodigo()) return buscarRec(n.izq, codigo);
        return buscarRec(n.der, codigo);
    }


 

    private NodoMedico minimoNodo(NodoMedico n) {
        while (n.izq != null) n = n.izq;
        return n;
    }

    /** InOrden: izquierda - raiz - derecha (orden ascendente). */
    public void inOrden() {
        System.out.print("InOrden:   ");
        inOrdenRec(raiz);
        System.out.println();
    }

    private void inOrdenRec(NodoMedico n) {
        if (n != null) {
            inOrdenRec(n.izq);
            System.out.print("[" + n.dato.getCodigo() + "-" + n.dato.getNombre() + "] ");
            inOrdenRec(n.der);
        }
    }

    /** PreOrden: raiz - izquierda - derecha. */
    public void preOrden() {
        System.out.print("PreOrden:  ");
        preOrdenRec(raiz);
        System.out.println();
    }

    private void preOrdenRec(NodoMedico n) {
        if (n != null) {
            System.out.print("[" + n.dato.getCodigo() + "-" + n.dato.getNombre() + "] ");
            preOrdenRec(n.izq);
            preOrdenRec(n.der);
        }
    }
    public void postOrden() {
        System.out.print("PostOrden: ");
        postOrdenRec(raiz);
        System.out.println();
    }

    private void postOrdenRec(NodoMedico n) {
        if (n != null) {
            postOrdenRec(n.izq);
            postOrdenRec(n.der);
            System.out.print("[" + n.dato.getCodigo() + "-" + n.dato.getNombre() + "] ");
        }
    }
    public int altura() { return alturaRec(raiz); }

    private int alturaRec(NodoMedico n) {
        if (n == null) return 0;
        int izq = alturaRec(n.izq);
        int der = alturaRec(n.der);
        return (izq > der ? izq : der) + 1;
    }


    public void eliminar1(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

    public void eliminar(int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}