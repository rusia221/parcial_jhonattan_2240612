package com.mycompany.parcial_jhonattan_2240612;

import control.Control;
import modelo.Tecnologia;
import vista.Vista;

public class Parcial_jhonattan_2240612 {
    public static void main(String[] args) {
        // Inicializamos los componentes
        Vista v = new Vista();
        Tecnologia t = new Tecnologia(1); // Se redimensionará en el controlador
        
        // Iniciamos el control
        Control c = new Control(t, v);
        c.ejecutar();
    }
}
