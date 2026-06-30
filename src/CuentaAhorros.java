class CuentaAhorros extends Cuenta {

    public CuentaAhorros(double saldo) {
        super(saldo);
    }

    @Override
    public void retirar(double monto) {
        if (getSaldo() - monto >= 100) {
            super.retirar(monto);
        } else {
            System.out.println("Debe mantener mínimo 100");
        }
    }
}