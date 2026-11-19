
public class MainProducto {

    public static void main(String[] args) {
        
        Producto producto1 = new Producto("P-001", "Teclado Mecanico", 180000, 10);
        System.out.println("Producto: " + producto1.getNombre());
        System.out.println("Precio: $" + producto1.getPrecio());
        System.out.println("Stock: " + producto1.getStock());

        producto1.vender(3);
        producto1.vender(20);
        producto1.reabastecer(5);
        System.out.println("Stock final: " + producto1.getStock());
    }
}
