public class MainFiguras {

    public static void main(String[] args) {
// Figura f = new Figura("X"); ERROR: no se puede instanciar
        Figura[] figuras = {
            new Circulo(5),
            new Triangulo(4, 6),
            new Cuadrado(4),
            new Rectangulo(6, 3),
            new Rombo(8, 5),
            new Pentagono(6, 4.13),
            new Hexagono(6, 5.2),
            new Trapecio(10, 6, 4),
            new Paralelogramo(7, 3)
        };

        for (Figura f : figuras) {
            f.mostrar();
            System.out.println("---");
        }
    }
}
