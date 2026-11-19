public class PagoPSE extends MedioPago {

    private String banco;

    public PagoPSE(double monto, String banco) {
        super(monto);
        this.banco = banco;
    }

    @Override
    public void procesarPago() {
        // 1. Simular la redireccion al banco
        System.out.println("Redirigiendo a la pagina de " + banco + "...");
        // 2. Esperar la confirmacion
        System.out.println("Esperando confirmacion del banco...");
        // 3. Mostrar el resultado
        System.out.println("Pago de $" + monto + " confirmado por " + banco + ".");
    }
}
