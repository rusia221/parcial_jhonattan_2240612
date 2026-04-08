/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package control;

/**
 *
 * @author yese2
 */


import modelo.Tecnologia;
import modelo.Estudiante;
import vista.Vista;

public class Control {
    private Tecnologia curso;
    private final Vista view;

    public Control(Tecnologia curso, Vista view) {
        this.curso = curso;
        this.view = view;
    }

    public void ejecutar() {
        int cantidad = view.pedirCantidad();
        this.curso = new Tecnologia(cantidad);

        for (int i = 0; i < cantidad; i++) {
            Estudiante e = view.pedirEstudiante();
            curso.registrarEstudiante(e);
        }

        int opcion = 0;
        while (opcion != 5) {
            System.out.println("\n--- MENU DE OPCIONES ---");
            System.out.println("1. Mostrar lista ordenada (Ascendente)");
            System.out.println("2. Filtrar estudiantes por nota limite");
            System.out.println("3. Aplicar bono a Desarrollo");
            System.out.println("4. Modificar nota de un estudiante");
            System.out.println("5. Salir");
            System.out.print("Seleccione: ");
            
            opcion = Integer.parseInt(new java.util.Scanner(System.in).nextLine());

            switch (opcion) {
                case 1:
                    mostrarOrdenados();
                    break;
                case 2:
                    mostrarSuperiores();
                    break;
                case 3:
                    incrementarDesarrollo();
                    break;
                case 4:
                    modificarNota();
                    break;
                case 5:
                    System.out.println("Cerrando sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private void mostrarOrdenados() {
        view.mostrarEncabezadoOrdenados();
        Estudiante[] arr = curso.obtenerOrdenadosAsc();
        for (Estudiante e : arr) {
            view.mostrarFilaEstudiante(e);
        }
    }

    private void mostrarSuperiores() {
        double limite = view.pedirLimite();
        view.mostrarEncabezadoSuperiores();
        Estudiante[] arr = curso.filtrarPorLimite(limite);
        for (Estudiante e : arr) {
            view.mostrarFilaSuperior(e);
        }
    }

    private void incrementarDesarrollo() {
        double inc = view.pedirIncremento();
        curso.incrementarDesarrolloGeneral(inc);
        System.out.println("(!) Bono aplicado exitosamente.");
    }

    private void modificarNota() {
        int codigo = view.pedirCodigoParaModificar();
        int materia = view.pedirMateriaParaModificar();
        double nueva = view.pedirNuevaNota();
        curso.modificarNotaEstudiante(codigo, materia, nueva);
        System.out.println("(!) Proceso de modificacion finalizado.");
    }
}

