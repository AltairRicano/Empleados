public abstract class Empleado {
    private String nombre;
    private String id;
    private double salarioBase;

    public  Empleado(String nombre, String id, double salarioBase) {
        this.nombre = nombre;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public void setNombre(String nombre) {
            this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }

    public double getSalarioBase() {
        return salarioBase;
    }
    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void monstrarInfo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Id: " + id);
        System.out.println("Salario: " + salarioBase);
    }

}
