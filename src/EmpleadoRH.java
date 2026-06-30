class EmpleadoRH extends Empleado {

    public EmpleadoRH(String nombre, String apellidos, String puesto) {
        super(nombre, apellidos, puesto);
    }

    public void contratarEmpleado(Empleado e) {
        System.out.println("Contratado: " + e.getNombre() + " " + e.getApellidos());
    }
}