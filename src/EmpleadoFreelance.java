public class EmpleadoFreelance extends Empleado implements Beneficiable{
    private int horasTrabajadas;
    private double tarifaHora;
    private double salarioFinal;

    EmpleadoFreelance(String nombre, String id, int horasTrabajadas, double tarifaHora) {
        super(nombre, id, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    public double getTarifaHora() {
        return tarifaHora;
    }
    public void setTarifaHora(double tarifaHora) {
        this.tarifaHora = tarifaHora;
    }

    public void calcuarSalarioFinal() {
        this.salarioFinal = calcularSalario() + calcularBonificacion() - calcularDescuentoSeguro();

    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }

    @Override
    public double calcularBonificacion() {
        if( this.horasTrabajadas >= 160 ){
            return calcularSalario() * 0.05;
        }
        return 0;
    }
    @Override
    public double calcularDescuentoSeguro() {
        return calcularSalario() * 0.03;
    }

}
