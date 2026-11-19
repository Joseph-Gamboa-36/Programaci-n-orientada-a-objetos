public class Hexagono extends Figura {

    private double lado;
    private double apotema;

    public Hexagono(double lado, double apotema) {
        super("Hexagono");
        this.lado = lado;
        this.apotema = apotema;
    }

    @Override
    public double calcularArea() {
        double perimetro = 6 * lado;
        return (perimetro * apotema) / 2;
    }
}
