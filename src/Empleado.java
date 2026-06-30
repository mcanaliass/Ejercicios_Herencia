class Empleado {
    private String nombre;
    private String apellidos;
    private String puesto;

    private static final int HORAS_TRABAJADAS_DIA = 8;
    private static final double PAGO_HORA = 10;

    public Empleado(String nombre, String apellidos, String puesto) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void trabajar() {
        System.out.println(nombre + " trabaja como " + puesto);
    }

    public double calcularSalario() {
        return HORAS_TRABAJADAS_DIA * 5 * 4 * PAGO_HORA;
    }
}

