package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model;

import java.time.LocalDate;
import java.util.Date;

public class Base implements CalcularPrecio{
    protected String codigo;
    protected int precioBase;
    protected String nombreBase;
    protected String estadoConstruccion;
    protected int cantidadNucleos;
    protected int cantidadArmamento;
    protected LocalDate fechaConstruccion;
    protected Proveedor proveedor;

    public Base (){
    }

    public Base(String codigo, int precioBase, String nombreBase, String estadoConstruccion, int cantidadNucleos, int cantidadArmamento, LocalDate fechaConstruccion, Proveedor proveedor) {
        this.codigo = codigo;
        this.precioBase = precioBase;
        this.nombreBase = nombreBase;
        this.estadoConstruccion = estadoConstruccion;
        this.cantidadNucleos = cantidadNucleos;
        this.cantidadArmamento = cantidadArmamento;
        this.fechaConstruccion = fechaConstruccion;
        this.proveedor =  proveedor;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        this.precioBase = precioBase;
    }

    public String getNombreBase() {
        return nombreBase;
    }

    public void setNombreBase(String nombreBase) {
        this.nombreBase = nombreBase;
    }

    public String getEstadoConstruccion() {
        return estadoConstruccion;
    }

    public void setEstadoConstruccion(String estadoConstruccion) {
        this.estadoConstruccion = estadoConstruccion;
    }

    public int getCantidadNucleos() {
        return cantidadNucleos;
    }

    public void setCantidadNucleos(int cantidadNucleos) {
        this.cantidadNucleos = cantidadNucleos;
    }

    public int getCantidadArmamento() {
        return cantidadArmamento;
    }

    public void setCantidadArmamento(int cantidadArmamento) {
        this.cantidadArmamento = cantidadArmamento;
    }

    public LocalDate getFechaConstruccion() {
        return fechaConstruccion;
    }

    public void setFechaConstruccion(LocalDate fechaConstruccion) {
        this.fechaConstruccion = fechaConstruccion;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }
    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    @Override
    public String toString() {
        return "Base{" +
                "codigo='" + codigo + '\'' +
                ", precioBase=" + precioBase +
                ", nombreBase='" + nombreBase + '\'' +
                ", estadoConstruccion='" + estadoConstruccion + '\'' +
                ", cantidadNucleos=" + cantidadNucleos +
                ", cantidadArmamento=" + cantidadArmamento +
                ", fechaConstruccion=" + fechaConstruccion +
                ", proveedor=" + proveedor +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        return 0;
    }


}
