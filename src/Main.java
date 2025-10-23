import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Cálculo de Figuras Geométricas (KC) ===");

        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo(5));
        figuras.add(new Rectangulo(4, 6));
        figuras.add(new Triangulo(3, 4, 5));

        for (Figura f : figuras) {
            f.mostrarDatos();
        }

        System.out.println("\nPrograma finalizado correctamente.");
    }
}
