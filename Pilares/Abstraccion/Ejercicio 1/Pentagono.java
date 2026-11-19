public class Pentagono extends Figura {

    private double lado;
    private double apotema;

    public Pentagono(double lado, double apotema) {
        super("Pentagono");
        this.lado = lado;
        this.apotema = apotema;
    }

    @Override
    public double calcularArea() {
        double perimetro = 5 * lado;
        return (perimetro * apotema) / 2;
    }
}
