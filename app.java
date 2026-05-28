
class Empleado {
    private String nombre;
    private double salario;

    Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    double getSalario() {
        return salario;
    }

    public double calcularSalarioAnual() {
        return getSalario() * 12;
    }

    void mostrarInformacion() {
        System.out.println("Nombre del empleado: " + nombre);
        System.out.println("Salario mensual: $" + getSalario());
        System.out.println("Salario anual: $" + calcularSalarioAnual());
    }
}

class Main {
    public static void main(String[] args) {

        Empleado empleado1 = new Empleado("Carlos Pérez", 2500);

        empleado1.mostrarInformacion();
    }
}