/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.util.Scanner;

import modelo.Estudiante;

/**
 *
 * @author yese2
 */
public class Vista { 
    private final Scanner scanner = new Scanner(System.in);

    public int pedirCantidad() {
        System.out.print("Cuantos estudiantes desea registrar?: ");
        return leerEntero();
    }

    public Estudiante pedirEstudiante() {
        System.out.println("\n--- Registro de Estudiante ---");
        
        int codigo = 0;
        while (codigo <= 21000) {
            System.out.print("Codigo: ");
            codigo = leerEntero();
            if (codigo <= 21000) {
                System.out.println("(!) Error: El codigo debe ser mayor a 21000.");
            }
        }

        String nombre = "";
        boolean nombreValido = false;
        while (!nombreValido) {
            System.out.print("Nombre: ");
            nombre = scanner.nextLine().trim();
            
            if (nombre.isEmpty()) {
                System.out.println("(!) Error: El nombre no puede estar vacio.");
            } else {
                boolean tieneNumeros = false;
                for (int i = 0; i < nombre.length(); i++) {
                    char c = nombre.charAt(i);
                    if (c >= '0' && c <= '9') {
                        tieneNumeros = true;
                        break;
                    }
                }
                
                if (tieneNumeros) {
                    System.out.println("(!) Error: El nombre no puede contener numeros.");
                } else {
                    nombreValido = true;
                }
            }
        }

        System.out.print("Nota Software: ");
        double s = leerDouble();
        System.out.print("Nota Hardware: ");
        double h = leerDouble();
        System.out.print("Nota Matematica: ");
        double m = leerDouble();

        return new Estudiante(nombre, codigo, s, h, m);
    }

    public double pedirLimite() {
        System.out.print("Ingrese nota limite (0.0 - 5.0): ");
        return leerDouble();
    }

    public double pedirIncremento() {
        System.out.print("Ingrese incremento para Desarrollo (0.0 - 0.5): ");
        return leerDouble();
    }

    public int pedirCodigoParaModificar() {
        System.out.print("Codigo del estudiante a modificar: ");
        return leerEntero();
    }

    public int pedirMateriaParaModificar() {
        System.out.println("Materias: 1=Software, 2=Hardware, 3=Matematica");
        System.out.print("Seleccione materia: ");
        int op = leerEntero();
        if (op < 1 || op > 3) op = 1; 
        return op;
    }

    public double pedirNuevaNota() {
        System.out.print("Nueva nota (0-5): ");
        return leerDouble();
    }

    public void mostrarEncabezadoOrdenados() {
        System.out.println("\nNombre | Codigo | Desarrollo | Matematica | Definitiva | Estado");
        System.out.println("------------------------------------------------------------------");
    }

    public void mostrarFilaEstudiante(Estudiante e) {
        System.out.println(
            e.getNombre() + " | " +
            e.getCodigo() + " | " +
            String.format("%.2f", e.getDesarrollo().getValor()) + " | " +
            String.format("%.2f", e.getMatematica().getValor()) + " | " +
            String.format("%.2f", e.getDefinitiva()) + " | " +
            e.getEstado()
        );
    }

    public void mostrarEncabezadoSuperiores() {
        System.out.println("\nCodigo | Nombre | Definitiva");
        System.out.println("----------------------------");
    }

    public void mostrarFilaSuperior(Estudiante e) {
        System.out.println(e.getCodigo() + " | " + e.getNombre() + " | " + String.format("%.2f", e.getDefinitiva()));
    }

    private int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception ex) {
                System.out.print("(!) Ingrese un numero entero valido: ");
            }
        }
    }

    private double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (Exception ex) {
                System.out.print("(!) Ingrese un numero decimal valido: ");
            }
        }
    }
}

