public class Main {

    public static void main(String[] args) {

        System.out.println("=== EJERCICIO 1 ===");
        Gato gato = new Gato();
        gato.hacerSonido();

        System.out.println("\n=== EJERCICIO 2 ===");
        Rectangulo rect = new Rectangulo(5, 3);
        Circulo circ = new Circulo(2);

        System.out.println("Area rectangulo: " + rect.calcularArea());
        System.out.println("Perimetro rectangulo: " + rect.calcularPerimetro());
        System.out.println("Area circulo: " + circ.calcularArea());
        System.out.println("Perimetro circulo: " + circ.calcularPerimetro());

        System.out.println("\n=== EJERCICIO 3 ===");
        Empleado emp = new Empleado("Maria", "Canalias", "Developer");
        emp.trabajar();
        System.out.println("Salario: " + emp.calcularSalario());

        EmpleadoRH rh = new EmpleadoRH("Carlos", "Perez", "RH");
        rh.contratarEmpleado(emp);

        System.out.println("\n=== EJERCICIO 4 ===");
        CuentaAhorros cuenta = new CuentaAhorros(500);

        cuenta.retirar(300); // válido
        cuenta.retirar(150); // inválido

        System.out.println("Saldo actual: " + cuenta.getSaldo());
    }
}