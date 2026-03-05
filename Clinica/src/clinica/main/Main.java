package clinica.main;

import clinica.moduloA.modelo.Paciente;
import clinica.moduloA.estructura.ColaPacientes;
import clinica.moduloB.modelo.Diagnostico;
import clinica.moduloB.estructura.PilaHistorial;
import clinica.moduloC.modelo.Medico;
import clinica.moduloC.estructura.BST_Medicos;

/** Prueba los tres modulos del sistema. */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA CLINICA VIDASPLUS ===\n");

        // ---- MODULO A: Cola de Urgencias ----
        System.out.println("===== MODULO A: COLA DE URGENCIAS =====");

        ColaPacientes cola = new ColaPacientes();
        cola.enqueue(new Paciente("1098765432", "Carlos Perez",   "2025-03-01", 3, "Fiebre alta"));
        cola.enqueue(new Paciente("1045231890", "Maria Gonzalez", "2025-03-01", 1, "Paro cardiaco"));
        cola.enqueue(new Paciente("1067890123", "Luis Ramirez",   "2025-03-01", 5, "Revision general"));
        cola.enqueue(new Paciente("1078901234", "Ana Martinez",   "2025-03-01", 2, "Fractura de brazo"));
        cola.enqueue(new Paciente("1089012345", "Pedro Sanchez",  "2025-03-01", 4, "Dolor de cabeza"));
        cola.enqueue(new Paciente("1090123456", "Laura Herrera",  "2025-03-01", 3, "Vomito y diarrea"));

        System.out.println("\nCola inicial:");
        cola.mostrarCola();

        System.out.println("\n-- Atendiendo 3 pacientes --");
        for (int i = 1; i <= 3; i++) {
            Paciente p = cola.dequeue();
            if (p != null) System.out.println("Turno " + i + ": " + p.getNombre());
        }

        System.out.println("\nCola despues de las atenciones:");
        cola.mostrarCola();

        // ---- MODULO B: Historial Clinico ----
        System.out.println("\n===== MODULO B: HISTORIAL CLINICO =====");

        Paciente pA = new Paciente("1111111111", "Juan Moreno",  "2025-02-15", 2, "Dolor pecho");
        Paciente pB = new Paciente("2222222222", "Sofia Vargas", "2025-02-20", 4, "Gripa fuerte");

        PilaHistorial histA = new PilaHistorial();
        PilaHistorial histB = new PilaHistorial();

        histA.push(new Diagnostico("2025-01-10", "Hipertension leve", "Enalapril 5mg",      "Dr. Rodriguez"));
        histA.push(new Diagnostico("2025-01-25", "Gripa viral",       "Acetaminofen 500mg", "Dra. Torres"));
        histA.push(new Diagnostico("2025-02-10", "Dolor lumbar",      "Ibuprofeno 400mg",   "Dr. Mendez"));
        histA.push(new Diagnostico("2025-02-15", "Dolor en el pecho", "Nitroglicerina",     "Dr. Gomez"));

        histB.push(new Diagnostico("2025-01-05", "Amigdalitis",      "Amoxicilina 500mg", "Dra. Lopez"));
        histB.push(new Diagnostico("2025-01-20", "Otitis",           "Cipro otico",       "Dr. Silva"));
        histB.push(new Diagnostico("2025-02-01", "Rinitis alergica", "Loratadina 10mg",   "Dra. Castro"));
        histB.push(new Diagnostico("2025-02-20", "Gripa con fiebre", "Acetaminofen 1g",   "Dr. Perez"));

        System.out.println("\nHistorial de " + pA.getNombre() + ":");
        histA.mostrarHistorial();
        System.out.println("\nHistorial de " + pB.getNombre() + ":");
        histB.mostrarHistorial();

        System.out.println("\n-- Ultimo diagnostico (peek) --");
        System.out.println("\n" + pA.getNombre() + ":");
        Diagnostico uA = histA.peek();
        if (uA != null) uA.mostrar();
        System.out.println("\n" + pB.getNombre() + ":");
        Diagnostico uB = histB.peek();
        if (uB != null) uB.mostrar();

        System.out.println("\n-- Pop en " + pA.getNombre() + " --");
        Diagnostico eliminado = histA.pop();
        if (eliminado != null) System.out.println("Eliminado: " + eliminado.getDiagnostico());
        System.out.println("\nHistorial actualizado:");
        histA.mostrarHistorial();

        // ---- MODULO C: BST de Medicos ----
        System.out.println("\n===== MODULO C: BST DE MEDICOS =====");

        BST_Medicos arbol = new BST_Medicos();
        arbol.insertar(new Medico(50, "Dr. Carlos Mendez", "Cardiologia",      "manana", 120));
        arbol.insertar(new Medico(30, "Dra. Ana Torres",   "Pediatria",        "tarde",   85));
        arbol.insertar(new Medico(70, "Dr. Luis Gomez",    "Traumatologia",    "noche",  200));
        arbol.insertar(new Medico(20, "Dra. Sofia Rios",   "Neurologia",       "manana",  60));
        arbol.insertar(new Medico(40, "Dr. Pedro Vargas",  "Medicina Interna", "tarde",  150));
        arbol.insertar(new Medico(60, "Dra. Laura Castro", "Ginecologia",      "manana",  95));
        arbol.insertar(new Medico(80, "Dr. Jorge Silva",   "Cirugia General",  "noche",  310));
        arbol.insertar(new Medico(10, "Dra. Maria Lopez",  "Urgencias",        "tarde",  180));

        System.out.println("\nAltura inicial: " + arbol.altura());
        arbol.inOrden();
        arbol.preOrden();
        arbol.postOrden();

        System.out.println("\n-- Busquedas --");
        Medico r1 = arbol.buscar(40);
        System.out.println("\nBuscar 40: " + (r1 != null ? "Encontrado" : "No encontrado"));
        if (r1 != null) r1.mostrar();

        Medico r2 = arbol.buscar(80);
        System.out.println("\nBuscar 80: " + (r2 != null ? "Encontrado" : "No encontrado"));
        if (r2 != null) r2.mostrar();

        Medico r3 = arbol.buscar(99);
        System.out.println("\nBuscar 99: " + (r3 != null ? "Encontrado" : "No encontrado"));

        System.out.println("\n-- Eliminaciones --");

        System.out.println("\nEliminar nodo HOJA (codigo 10):");
        arbol.eliminar(10);
        arbol.inOrden();
        System.out.println("Altura: " + arbol.altura());

        System.out.println("\nEliminar nodo con UN HIJO (codigo 20):");
        arbol.eliminar(20);
        arbol.inOrden();
        System.out.println("Altura: " + arbol.altura());

        System.out.println("\nEliminar nodo con DOS HIJOS (codigo 50):");
        arbol.eliminar(50);
        arbol.inOrden();
        System.out.println("Altura: " + arbol.altura());

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}
