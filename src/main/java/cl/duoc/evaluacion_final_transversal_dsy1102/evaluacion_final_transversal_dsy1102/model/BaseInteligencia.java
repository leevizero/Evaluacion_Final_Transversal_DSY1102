package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model;
import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model.Base;

import java.io.Serializable;
import java.time.LocalDate;

public class BaseInteligencia extends Base implements CalcularPrecio{
    private int cantidadComputadores;
    private int cantidadEspias;
    private int cantidadRadios;
    private int cantidadAntenas;

    public BaseInteligencia() {
    }

    public BaseInteligencia(String codigo, int precioBase, String nombreBase, String estadoConstruccion, int cantidadNucleos, int cantidadArmamento, LocalDate fechaConstruccion, Proveedor proveedor, int cantidadComputadores, int cantidadEspias, int cantidadRadios, int cantidadAntenas) {
        super(codigo, precioBase, nombreBase, estadoConstruccion, cantidadNucleos, cantidadArmamento, fechaConstruccion, proveedor);
        this.cantidadComputadores = cantidadComputadores;
        this.cantidadEspias = cantidadEspias;
        this.cantidadRadios = cantidadRadios;
        this.cantidadAntenas = cantidadAntenas;
    }

    public int getCantidadComputadores() {
        return cantidadComputadores;
    }

    public void setCantidadComputadores(int cantidadComputadores) {
        this.cantidadComputadores = cantidadComputadores;
    }

    public int getCantidadEspias() {
        return cantidadEspias;
    }

    public void setCantidadEspias(int cantidadEspias) {
        this.cantidadEspias = cantidadEspias;
    }

    public int getCantidadRadios() {
        return cantidadRadios;
    }

    public void setCantidadRadios(int cantidadRadios) {
        this.cantidadRadios = cantidadRadios;
    }

    public int getCantidadAntenas() {
        return cantidadAntenas;
    }

    public void setCantidadAntenas(int cantidadAntenas) {
        this.cantidadAntenas = cantidadAntenas;
    }

    @Override
    public String toString() {
        return super.toString() + "BaseInteligencia{" +
                "cantidadComputadores=" + cantidadComputadores +
                ", cantidadEspias=" + cantidadEspias +
                ", cantidadRadios=" + cantidadRadios +
                ", cantidadAntenas=" + cantidadAntenas +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        if (cantidadAntenas>4){
            return super.precioBase + 50000;
        }
        return 0;
    }
}
