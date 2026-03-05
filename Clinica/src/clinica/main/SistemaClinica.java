package clinica.main;

import clinica.moduloA.modelo.Paciente;
import clinica.moduloA.estructura.ColaPacientes;
import clinica.moduloB.modelo.Diagnostico;
import clinica.moduloB.estructura.PilaHistorial;
import clinica.moduloC.modelo.Medico;
import clinica.moduloC.estructura.BST_Medicos;

/** Integracion de los tres modulos. Punto adicional de bonificacion. */
public class SistemaClinica {

    public static void main(String[] args) {

        System.out.println("=== INTEGRACION CLINICA VIDASPLUS ===\n");

        BST_Medicos bst = new BST_Medicos();
        bst.insertar(new Medico(50, "Dr. Carlos Mendez", "Cardiologia",      "manana", 120));
        bst.insertar(new Medico(30, "Dra. Ana Torres",   "Pediatria",        "tarde",   85));
        bst.insertar(new Medico(70, "Dr. Luis Gomez",    "Traumatologia",    "noche",  200));
        bst.insertar(new Medico(20, "Dra. Sofia Rios",   "Neurologia",       "manana",  60));
        bst.insertar(new Medico(40, "Dr. Pedro Vargas",  "Medicina Interna", "tarde",  150));
        bst.insertar(new Medico(60, "Dra. Laura Castro", "Ginecologia",      "manana",  95));
        bst.insertar(new Medico(80, "Dr. Jorge Silva",   "Cirugia General",  "noche",  310));
        bst.insertar(new Medico(10, "Dra. Maria Lopez",  "Urgencias",        "tarde",  180));

        System.out.print("Medicos -> ");
        bst.inOrden();

        // 1. Registrar 5 pacientes
        System.out.println("\n-- Paso 1: Registrar pacientes --");
        ColaPacientes cola = new ColaPacientes();
        cola.enqueue(new Paciente("1098765432", "Carlos Perez",   "2025-03-01", 3, "Fiebre alta"));
        cola.enqueue(new Paciente("1045231890", "Maria Gonzalez", "2025-03-01", 1, "Dolor en el pecho"));
        cola.enqueue(new Paciente("1067890123", "Luis Ramirez",   "2025-03-01", 5, "Revision general"));
        cola.enqueue(new Paciente("1078901234", "Ana Martinez",   "2025-03-01", 2, "Fractura de brazo"));
        cola.enqueue(new Paciente("1089012345", "Pedro Sanchez",  "2025-03-01", 4, "Dolor de cabeza"));
        System.out.println("5 pacientes en cola.");

        // 2. Atender al primero y registrar 3 diagnosticos
        System.out.println("\n-- Paso 2: Atender primer paciente --");
        Paciente primero = cola.dequeue();
        if (primero == null) return;

        System.out.println("Paciente: " + primero.getNombre());
        PilaHistorial historial = new PilaHistorial();
        historial.push(new Diagnostico("2025-03-01", "Fiebre viral",        "Acetaminofen 500mg", "Dr. Pedro Vargas"));
        historial.push(new Diagnostico("2025-03-01", "Deshidratacion leve", "Suero oral",         "Dr. Pedro Vargas"));
        historial.push(new Diagnostico("2025-03-01", "Faringitis aguda",    "Amoxicilina 500mg",  "Dr. Pedro Vargas"));
        historial.mostrarHistorial();

        // 3. Buscar medico del primer diagnostico en el BST (Dr. Pedro Vargas, codigo 40)
        System.out.println("\n-- Paso 3: Buscar medico en BST (codigo 40) --");
        Medico m = bst.buscar(40);
        if (m != null) m.mostrar();
        else System.out.println("No encontrado.");

        // 4. Estado final
        System.out.println("\n-- Paso 4: Estado final --");
        cola.mostrarCola();
        historial.mostrarHistorial();
        bst.inOrden();
        System.out.println("Altura: " + bst.altura());

        // 5. Eliminar el medico con mas pacientes (Dr. Jorge Silva, 310, codigo 80)
        System.out.println("\n-- Paso 5: Eliminar medico con mas pacientes (codigo 80) --");
        bst.eliminar(80);
        bst.inOrden();
        System.out.println("Nueva altura: " + bst.altura());

        System.out.println("\n=== FIN ===");
    }
}