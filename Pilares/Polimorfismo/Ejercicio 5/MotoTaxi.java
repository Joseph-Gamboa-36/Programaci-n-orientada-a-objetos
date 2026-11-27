// Reto de andamiaje: cuarta clase hija con un metodo propio
public class MotoTaxi extends Vehiculo {
    public MotoTaxi(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("MotoTaxi " + placa +
                           " esquiva el trafico a 40 km/h.");
    }

    // Metodo propio de MotoTaxi (no lo tienen los otros)
    public void recogerPasajero() {
        System.out.println("MotoTaxi " + placa + ": pasajero recogido, casco entregado.");
    }
}
