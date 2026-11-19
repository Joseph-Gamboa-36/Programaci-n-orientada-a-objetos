public class Aprendiz {

    private String documento;
    private String nombre;
    private int edad;
    private double notaFinal;

    public Aprendiz(String documento, String nombre, int edad, double notaFinal) {
        this.documento = documento;
        this.nombre = nombre;
        this.edad = edad;
        this.notaFinal = notaFinal;
    }

    // Getters
    public String getdocumento() {
        return documento;
    }

    public String getnombre() {
        return nombre;
    }

    public int getedad() {
        return edad;
    }

    public double getnotaFinal() {
        return notaFinal;
    }

    public void setedad(int edad) {
    if (edad >= 0 && edad <= 100) {
        this.edad = edad;
    } else {
        System.out.println("Edad invalida. Debe estar entre 0 y 100.");
    }
}

    public void setnotaFinal(double notaFinal) {
        if (notaFinal >= 0.0 && notaFinal <= 5.0) {
            this.notaFinal = notaFinal;
        } else {
            System.out.println("Nota invalida. Debe estar entre 0.0 y 5.0.");
        }
    }

    public boolean aprobo() {
        return notaFinal >= 3.5;
    }
  
    
}