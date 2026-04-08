package modelo;

public class Estudiante {
    private static final double PORCENTAJE_DESARROLLO = 0.55;
    private static final double PORCENTAJE_MATEMATICA = 0.45;
    private int codigo;
    private String nombre;
    private Desarrollo desarrollo;
    private Nota matematica;

    public Estudiante(String nombre, int codigo, double software, double hardware, double matematicas) {
        this.nombre = nombre;
        
        if(codigo <= 21000)
            throw new IllegalArgumentException("el codigo debe ser superior a 21000. valor recibido" + codigo);
        
        
        if(nombre == null || nombre.trim().isEmpty()) 
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        
        this.codigo = codigo;
        this.nombre = nombre.trim();
        this.desarrollo = new Desarrollo(software, hardware);
        this.matematica = new Nota(matematicas);
    }

    public double getDefinitiva() {
        return desarrollo.getValor() * PORCENTAJE_DESARROLLO + matematica.getValor() * PORCENTAJE_MATEMATICA;
    }

    public String getEstado() {
        return getDefinitiva() < 3.5 ? "NO APRUEBA" : "SI APRUEBA";
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Desarrollo getDesarrollo() {
        return desarrollo;
    }

    public Nota getMatematica() {
        return matematica;
    }
}
