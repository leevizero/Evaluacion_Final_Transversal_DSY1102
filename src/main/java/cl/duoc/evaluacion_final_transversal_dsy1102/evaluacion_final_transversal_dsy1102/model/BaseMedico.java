package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model;
import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model.Base;

import java.time.LocalDate;

public class BaseMedico extends Base implements CalcularPrecio{
    private int cantidadMedicamentos;
    private int capacidadAtencion;
    private int cantidadMaquinasOxigeno;

    public BaseMedico() {
    }

    public BaseMedico(String codigo, int precioBase, String nombreBase, String estadoConstruccion, int cantidadNucleos, int cantidadArmamento, LocalDate fechaConstruccion, Proveedor proveedor, int cantidadMedicamentos, int capacidadAtencion, int cantidadMaquinasOxigeno) {
        super(codigo, precioBase, nombreBase, estadoConstruccion, cantidadNucleos, cantidadArmamento, fechaConstruccion, proveedor);
        this.cantidadMedicamentos = cantidadMedicamentos;
        this.capacidadAtencion = capacidadAtencion;
        this.cantidadMaquinasOxigeno = cantidadMaquinasOxigeno;
    }

    public int getCantidadMedicamentos() {
        return cantidadMedicamentos;
    }

    public void setCantidadMedicamentos(int cantidadMedicamentos) {
        this.cantidadMedicamentos = cantidadMedicamentos;
    }

    public int getCapacidadAtencion() {
        return capacidadAtencion;
    }

    public void setCapacidadAtencion(int capacidadAtencion) {
        this.capacidadAtencion = capacidadAtencion;
    }

    public int getCantidadMaquinasOxigeno() {
        return cantidadMaquinasOxigeno;
    }

    public void setCantidadMaquinasOxigeno(int cantidadMaquinasOxigeno) {
        this.cantidadMaquinasOxigeno = cantidadMaquinasOxigeno;
    }

    @Override
    public String toString() {
        return super.toString() + "BaseMedico{" +
                "cantidadMedicamentos=" + cantidadMedicamentos +
                ", capacidadAtencion=" + capacidadAtencion +
                ", cantidadMaquinasOxigeno=" + cantidadMaquinasOxigeno +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        if (cantidadMedicamentos >= 20){
             return super.precioBase + 15000;
        }
        return 0;
    }
}
