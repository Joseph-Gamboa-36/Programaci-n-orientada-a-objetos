public class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;

    
    public CuentaBancaria(String numeroCuenta, String titular, double saldo){
    this.numeroCuenta = numeroCuenta;
    this.titular = titular;
    this.saldo = saldo;
    }

    //Getters - 

    public String getnumeroCuenta() {
        return numeroCuenta;
    }

    public String gettitular (){
        return titular;
    }

    public double getsaldo (){
        return saldo;
    }

    public void depositar(double cantidad){
       if (cantidad > 0) {
        this.saldo += cantidad;
        System.out.println("Deposito exitoso de $" + cantidad);

       }else {
        System.out.println("Error: La cantidad a depositar debe ser positiva");
       }
        
    }

public void retirar(double cantidad){
        if (cantidad <= 0 && cantidad <= saldo) {
            System.out.println("Error: La cantidad a retirar debe ser positiva");
        } else if (cantidad > saldo) {
            System.out.println("Error: Saldo insuficiente");
        } else {
            this.saldo -= cantidad;
            System.out.println("Retiro exitoso de $" + cantidad);
        }
    }


}