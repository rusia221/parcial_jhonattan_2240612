package modelo;

public class Desarrollo {
    private Nota software;
    private Nota hardware;

    public Desarrollo(double software, double hardware) {
        this.software = new Nota(software);
        this.hardware = new Nota(hardware);
    }

    public double getValor() {  
        return (software.getValor() + hardware.getValor()) / 2.0;
    }

    public void setSoftware(double valor) {
        this.software.setValor(valor);
    }
    
    public void setHardware(double valor) {
        this.hardware.setValor(valor);
    }

    public void incrementarSeguro(double extra) {
        if (extra < 0) extra = 0;
        if (extra > 0.5) extra = 0.5;
        software.setValor(software.getValor() + extra);
        hardware.setValor(hardware.getValor() + extra);
    }

}

