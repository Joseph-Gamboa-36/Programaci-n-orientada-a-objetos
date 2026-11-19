public class EmpleadoFreelance extends Empleado {

    private int proyectosTerminados;
    private double pagoPorProyecto;

    public EmpleadoFreelance(String nombre, String documento, int proyectos, double pagoPorProyecto) {
        super(nombre, documento);
        this.proyectosTerminados = proyectos;
        this.pagoPorProyecto = pagoPorProyecto;
    }

    @Override
    public double calcularPago() {
        // Si no termino ningun proyecto: 0 x pagoPorProyecto = $0 ese mes
        return proyectosTerminados * pagoPorProyecto;
    }
}
