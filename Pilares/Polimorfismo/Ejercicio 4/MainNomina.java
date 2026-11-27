public class MainNomina {
    public static void main(String[] args) {
        Empleado[] nomina = {
            new EmpleadoTiempoCompleto("Ana", 2500000),
            new EmpleadoTiempoCompleto("Luis", 3100000),
            new EmpleadoFreelance("Sofia", 4, 800000),
            new EmpleadoFreelance("Carlos", 2, 1200000),
            new EmpleadoPorHoras("Marta", 120, 15000),   // Reto: sin tocar el bucle
            new EmpleadoPorHoras("Jorge", 80, 18000)
        };

        double totalNomina = 0;
        for (Empleado e : nomina) {
            double pago = e.calcularSalario();
            // %,.0f muestra el valor sin decimales y con separador de miles
            System.out.printf("%s: $%,.0f%n", e.getNombre(), pago);
            totalNomina += pago;
        }

        System.out.printf("TOTAL NOMINA: $%,.0f%n", totalNomina);
    }
}
