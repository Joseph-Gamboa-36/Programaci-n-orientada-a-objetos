public class Main {
    public static void main(String[] args){
   
        CuentaBancaria cuenta1 = new CuentaBancaria ("Cuenta-875698", "Petroski", 10000000.0);
            

        String CuentaTitular = cuenta1.getnumeroCuenta();
        System.out.println (CuentaTitular);
        
        
    }

}

