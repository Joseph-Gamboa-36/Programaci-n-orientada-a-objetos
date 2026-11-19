public class MainAprendiz {
    public static void main(String[] args) {

    Aprendiz aprendiz1 = new Aprendiz("1090123456", "Laura Gomez", 18, 3.8);

    aprendiz1.setedad(19);
    aprendiz1.setnotaFinal(2.2);
    aprendiz1.setnotaFinal(4.0);
     
        System.out.println("Aprendiz: " + aprendiz1.getnombre());
        System.out.println("Edad: " + aprendiz1.getedad());
        System.out.println("Nota: " + aprendiz1.getnotaFinal());
        System.out.println("Aprobo? " + (aprendiz1.aprobo() ? "Si" : "No"));
}

}