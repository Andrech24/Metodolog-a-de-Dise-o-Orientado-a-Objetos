public abstract class Figura implements IFigura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("\nFigura: " + nombre);
        System.out.println("Área: " + String.format("%.2f", calcularArea()));
        System.out.println("Perímetro: " + String.format("%.2f", calcularPerimetro()));
    }
}
