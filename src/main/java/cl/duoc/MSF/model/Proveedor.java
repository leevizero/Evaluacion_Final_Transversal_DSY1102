package cl.duoc.MSF.model;

public class Proveedor {
    private String rutEmpresa;
    private String nombreProveedor;
    private String correoProveedor;
    private String telefono;
    private String rubro;

    public Proveedor(){}

    public Proveedor(String rutEmpresa, String nombreProveedor, String correoProveedor, String telefono, String rubro) {
        this.rutEmpresa = rutEmpresa;
        this.nombreProveedor = nombreProveedor;
        this.correoProveedor = correoProveedor;
        this.telefono = telefono;
        this.rubro = rubro;
    }

    public String getRutEmpresa() {
        return rutEmpresa;
    }

    public void setRutEmpresa(String rutEmpresa) {
        this.rutEmpresa = rutEmpresa;
    }

    public String getNombreProveedor() {
        return nombreProveedor;
    }

    public void setNombreProveedor(String nombreProveedor) {
        this.nombreProveedor = nombreProveedor;
    }

    public String getCorreoProveedor() {
        return correoProveedor;
    }

    public void setCorreoProveedor(String correoProveedor) {
        this.correoProveedor = correoProveedor;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRubro() {
        return rubro;
    }

    public void setRubro(String rubro) {
        this.rubro = rubro;
    }
    @Override
    public String toString(){
        return nombreProveedor + "( " + rutEmpresa + ")";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Proveedor proveedor = (Proveedor) o;
        return rutEmpresa != null && rutEmpresa.equalsIgnoreCase(proveedor.rutEmpresa);
    }

    @Override
    public int hashCode() {
        return rutEmpresa != null ? rutEmpresa.toUpperCase().hashCode() : 0;
    }
}
