package modelo;

public class Tecnologia {
    private Estudiante[] estudiantes;
    private int cantidadActual;
    
    public Tecnologia(int n){
        if(n<=0) n=1;
        this.estudiantes = new Estudiante[n];
        this.cantidadActual = 0;
    }
    
    public void registrarEstudiante(Estudiante nuevoEstudiante){
        if(cantidadActual < estudiantes.length){
            estudiantes[cantidadActual] = nuevoEstudiante;
            cantidadActual++;
        }
    }
    
    public Estudiante[] obtenerOrdenadosAsc(){
        Estudiante[] copia = getEstudiantesActuales();
        
        for (int i = 0; i < copia.length; i++) {
            for (int j = 0; j < copia.length - 1; j++) {
                // Si la nota actual es MAYOR a la siguiente, los intercambiamos
                if (copia[j].getDefinitiva() > copia[j + 1].getDefinitiva()) {
                    Estudiante temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }
        return copia;
    }
    
    public Estudiante[] filtrarPorLimite(double limite) {

        int contador = 0;
        for (int i = 0; i < cantidadActual; i++) {
            if (estudiantes[i].getDefinitiva() > limite) {
                contador++;
            }
        }

        Estudiante[] filtrados = new Estudiante[contador];
        int posicion = 0;
        for (int i = 0; i < cantidadActual; i++) {
            if (estudiantes[i].getDefinitiva() > limite) {
                filtrados[posicion] = estudiantes[i];
                posicion++;
            }
        }
        return filtrados;
    }
    
    public void incrementarDesarrolloGeneral(double cifra) {
        for (int i = 0; i < cantidadActual; i++) {
            estudiantes[i].getDesarrollo().incrementarSeguro(cifra);
        }
    }
    
    public void modificarNotaEstudiante(int codigo, int tipoNota, double nuevaNota) {
        for (int i = 0; i < cantidadActual; i++) {
            if (estudiantes[i].getCodigo() == codigo) {

                if (tipoNota == 1) {
                    estudiantes[i].getDesarrollo().setSoftware(nuevaNota);
                } 
                else if (tipoNota == 2) {
                    // Modifica solo Hardware usando Desarrollo
                    estudiantes[i].getDesarrollo().setHardware(nuevaNota);
                } 
                else if (tipoNota == 3) {
                    // Modifica Matemática accediendo directamente al objeto Nota
                    estudiantes[i].getMatematica().setValor(nuevaNota);
                }
                break; 
            }
        }
    }
    
    public Estudiante[] getEstudiantesActuales() {
        Estudiante[] reales = new Estudiante[cantidadActual];
        for (int i = 0; i < cantidadActual; i++) {
            reales[i] = estudiantes[i];
        }
        return reales;
    }
}

