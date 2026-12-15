package cl.duoc.MSF.model;

import java.time.LocalDate;

public abstract class Base implements CalcularPrecio {
    private String codigo;
    private int precioBase;
    private String nombreBase;
    private String estadoConstruccion;
    private int cantidadSoldados;
    private int cantidadArmamento;
    private LocalDate fechaConstruccion;
    private Proveedor proveedor;

    public Base() {
        this.estadoConstruccion = "Planos listos";
    }

    public Base(String codigo, int precioBase, String nombreBase, String estadoConstruccion, int cantidadSoldados, int cantidadArmamento, LocalDate fechaConstruccion, Proveedor proveedor) {
        this.codigo = codigo;
        this.precioBase = precioBase;
        this.nombreBase = nombreBase;
        this.estadoConstruccion = estadoConstruccion;
        this.cantidadSoldados = cantidadSoldados;
        this.cantidadArmamento = cantidadArmamento;
        this.fechaConstruccion = fechaConstruccion;
        this.proveedor = proveedor;
    }

    public abstract String getTipo();

    public double calcularPrecioFinal(double porcentajeDescuento) {
        double total = calcularCostoOperativo();
        if (porcentajeDescuento > 0 && porcentajeDescuento <= 100) {
            return total - (total * (porcentajeDescuento / 100.0));
        }
        return total;
    }

    public double getPrecioFinal() {
        return calcularCostoOperativo();
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public int getPrecioBase() { return precioBase; }
    public void setPrecioBase(int precioBase) { this.precioBase = precioBase; }

    public String getNombreBase() { return nombreBase; }
    public void setNombreBase(String nombreBase) { this.nombreBase = nombreBase; }

    public String getEstadoConstruccion() { return estadoConstruccion; }
    public void setEstadoConstruccion(String estadoConstruccion) { this.estadoConstruccion = estadoConstruccion; }

    public int getCantidadSoldados() { return cantidadSoldados; }
    public void setCantidadSoldados(int cantidadSoldados) { this.cantidadSoldados = cantidadSoldados; }

    public int getCantidadArmamento() { return cantidadArmamento; }
    public void setCantidadArmamento(int cantidadArmamento) { this.cantidadArmamento = cantidadArmamento; }

    public LocalDate getFechaConstruccion() { return fechaConstruccion; }
    public void setFechaConstruccion(LocalDate fechaConstruccion) { this.fechaConstruccion = fechaConstruccion; }

    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor proveedor) { this.proveedor = proveedor; }

    @Override
    public String toString() {
        return codigo + " - " + nombreBase;
    }
}
