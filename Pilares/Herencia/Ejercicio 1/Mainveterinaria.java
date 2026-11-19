public class Mainveterinaria {
    public static void main(String[] args) {

    Perro firulais = new  Perro("firulais", 10);
    Gato michi = new Gato("michi", 5);

    firulais.comer();
    firulais.hacerSonido();
    firulais.perseguirCola();

    michi.comer();
    michi.dormir();
    michi.hacerSonido();
    michi.ronronear();
    }
}
