package cl.duoc.MSF.model;

import java.time.LocalDate;

public class BaseCombate extends Base implements CalcularPrecio {
    private int cantidadAntiBalas;
    private int cantidadCascos;
    private int cantidadVisionNocturna;

    public BaseCombate() {
    }

    public BaseCombate(String codigo, int precioBase, String nombreBase, String estadoConstruccion, int cantidadNucleos, int cantidadArmamento, LocalDate fechaConstruccion, Proveedor proveedor, int cantidadAntiBalas, int cantidadCascos, int cantidadVisionNocturna) {
        super(codigo, precioBase, nombreBase, estadoConstruccion, cantidadNucleos, cantidadArmamento, fechaConstruccion, proveedor);
        this.cantidadAntiBalas = cantidadAntiBalas;
        this.cantidadCascos = cantidadCascos;
        this.cantidadVisionNocturna = cantidadVisionNocturna;
    }


    public int getCantidadAntiBalas() {
        return cantidadAntiBalas;
    }

    public void setCantidadAntiBalas(int cantidadAntiBalas) {
        this.cantidadAntiBalas = cantidadAntiBalas;
    }

    public int getCantidadCascos() {
        return cantidadCascos;
    }

    public void setCantidadCascos(int cantidadCascos) {
        this.cantidadCascos = cantidadCascos;
    }

    public int getCantidadVisionNocturna() {
        return cantidadVisionNocturna;
    }

    public void setCantidadVisionNocturna(int cantidadVisionNocturna) {
        this.cantidadVisionNocturna = cantidadVisionNocturna;
    }

    @Override
    public String toString() {
        return super.toString() + "BaseCombate{" +
                "cantidadAntiBalas=" + cantidadAntiBalas +
                ", cantidadCascos=" + cantidadCascos +
                ", cantidadVisionNocturna=" + cantidadVisionNocturna +
                '}';
    }

    @Override
    public double calcularCostoOperativo() {
        if (cantidadAntiBalas>6){
            return getPrecioBase()+20000;
        }
        return getPrecioBase();
    }
    @Override
    public String getTipo(){
        return "Combate";
    }

}
