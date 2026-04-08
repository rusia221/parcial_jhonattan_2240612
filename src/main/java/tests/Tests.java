/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tests;

import modelo.Tecnologia;
import modelo.Estudiante;
import modelo.Desarrollo;
import modelo.Nota;

/**
 *
 * @author yese2
 */
public class Tests {
    public static void main(String[] args) {
        System.out.println("=== INICIO DE PRUEBAS MANUALES ===\n");

        Nota n = new Nota(6.5); 
        if (n.getValor() == 5.0) {
            System.out.println("Nota: Se normalizo 6.5 a 5.0");
        } else {
            System.out.println("Nota: No normalizo el valor superior");
        }

        Desarrollo d = new Desarrollo(3.0, 4.0);
        if (d.getValor() == 3.5) {
            System.out.println("[OK] Desarrollo: El promedio de 3 y 4 es 3.5");
        }
        
        d.incrementarSeguro(0.5);
        if (d.getValor() == 4.0) {
            System.out.println("[OK] Desarrollo: El incremento de 0.5 funciono (3.5 + 0.5 = 4.0)");
        }

        Estudiante e = new Estudiante("Pepe", 22001, 4.0, 4.0, 3.0);
        if (e.getDefinitiva() == 3.55) {
            System.out.println("[OK] Estudiante: La definitiva de Pepe es 3.55");
        }

        Tecnologia tec = new Tecnologia(2);
        Estudiante e1 = new Estudiante("Zulma", 22010, 1.0, 1.0, 1.0); 
        Estudiante e2 = new Estudiante("Andres", 22020, 5.0, 5.0, 5.0); 
        
        tec.registrarEstudiante(e1);
        tec.registrarEstudiante(e2);
        
        if (tec.getEstudiantesActuales().length == 2) {
            System.out.println("[OK] Tecnologia: Se registraron 2 estudiantes correctamente");
        }

        Estudiante[] ordenados = tec.obtenerOrdenadosAsc();
        if (ordenados[0].getNombre().equals("Zulma")) {
            System.out.println("[OK] Tecnologia: El ordenamiento ascendente puso al de menor nota primero");
        }

        tec.modificarNotaEstudiante(22010, 3, 5.0); 
        if (e1.getMatematica().getValor() == 5.0) {
            System.out.println("[OK] Tecnologia: Se modifico la nota de Zulma correctamente");
        }

        System.out.println("\n=== PRUEBAS FINALIZADAS ===");
    }
}

