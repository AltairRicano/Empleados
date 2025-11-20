public class EmpleadoTiempoCompleto extends Empleado implements Beneficiable{
    private int antiguedad;
    private String departamento;

    public EmpleadoTiempoCompleto(String nombre, String id, double salarioBase, int antiguedad, String departamento) {
        super(nombre, id, salarioBase);
        this.antiguedad = antiguedad;
        this.departamento = departamento;
    }

    public int getAntiguedad() {
        return antiguedad;
    }
    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public String getDepartamento() {
        return this.departamento;
    }
    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public double calcularBonificacion(){
        return getSalarioBase() * (antiguedad * 0.10);
    }

    public double calcularSalario(){
        return getSalarioBase() + calcularBonificacion();
    }

    @Override
    public double calcularDescuentoSeguro() {
        return calcularSalario() * 0.05;
    }

}
