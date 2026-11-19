public class MainNomina {

    public static void main(String[] args) {
        EmpleadoFijo ef = new EmpleadoFijo("Ana Rios", "1111", 2200000);
        EmpleadoPorHoras eh = new EmpleadoPorHoras("Luis Mora", "2222", 80, 15000);
        EmpleadoFreelance fl = new EmpleadoFreelance("Sara Diaz", "3333", 3, 900000);
        EmpleadoFreelance flSinProyectos = new EmpleadoFreelance("Juan Paez", "4444", 0, 900000);

        ef.mostrarRecibo();
        System.out.println("---");
        eh.mostrarRecibo();
        System.out.println("---");
        fl.mostrarRecibo();
        System.out.println("---");
        flSinProyectos.mostrarRecibo(); // Sin proyectos: pago $0
    }
}
