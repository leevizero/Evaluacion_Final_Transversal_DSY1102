package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model;
import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model.Base;
public class BaseAdministrativo extends Base implements CalcularPrecio {
    private int capacidadComedor;
    private String materialesConstruccion;

    public BaseAdministrativo() {
    }

    public BaseAdministrativo(int capacidadComedor, String materialesConstruccion) {
        this.capacidadComedor = capacidadComedor;
        this.materialesConstruccion = materialesConstruccion;
    }

    public int getCapacidadComedor() {
        return capacidadComedor;
    }

    public void setCapacidadComedor(int capacidadComedor) {
        this.capacidadComedor = capacidadComedor;
    }

    public String getMaterialesConstruccion() {
        return materialesConstruccion;
    }

    public void setMaterialesConstruccion(String materialesConstruccion) {
        this.materialesConstruccion = materialesConstruccion;
    }
    @Override
    public String getTipo(){
        return "Administrativo";
    }
    @Override
    public String toString() {
        return super.toString() + "BaseAdministrativo{" +
                "capacidadComedor=" + capacidadComedor +
                ", materialesConstruccion='" + materialesConstruccion + '\'' +
                '}';
    }

    @Override
    public double calcularPrecioFinal() {
        if (capacidadComedor>200){
            return super.precioBase + 30000;
        }
        return 0;
    }
}
