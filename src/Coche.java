import java.util.Scanner;

public class Coche {

    private int numBastidor;
    private String marca;
    private enum Color {
        blanco,
        rojo,
        azul,
        verde
    }
    private enum Combustion {
        electrico,
        hibrido,
        gasoil,
        gasolina
    }
    private Color color;
    private Combustion combustion;
    public Coche(int numBastidor, String marca, Color color, Combustion combustion) {
        this.numBastidor = numBastidor;
        this.marca = marca;
        this.color = color;
        this.combustion = combustion;
    }
    public int getNumBastidor() {
        return numBastidor;
    }

    public void setNumBastidor(int numBastidor) {
        this.numBastidor = numBastidor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Combustion getCombustion() {
        return combustion;
    }

    public void setCombustion(Combustion combustion) {
        this.combustion = combustion;
    }
    public static void mostrarInformacion(Coche coche) {
        System.out.println("Número de Bastidor: " + coche.getNumBastidor());
        System.out.println("Marca: " + coche.getMarca());
        System.out.println("Color: " + coche.getColor());
        System.out.println("Combustion: " + coche.getCombustion());
    }
    public static Coche factoriaCoche(String cocheActual, Scanner sc) {
        System.out.println("Introduce el numero de Bastidor: ");
        int numBastidor = sc.nextInt();
        System.out.println("Introduce la Marca: ");
        String marca = sc.next();
        System.out.println("Introduce el Color (blanco, rojo, azul, verde): ");
        String color1 = sc.next().toLowerCase();
        Color color = Color.valueOf(color1);
        sc.nextLine();
        System.out.println("Introduce el tipo de Combustion (electrico, hibrido, gasoil, gasolina): ");
        String combustion1 = sc.next().toLowerCase();
        Combustion combustion = Combustion.valueOf(combustion1);
        Coche coche = new Coche(numBastidor,marca,color,combustion);
        return coche;
    }
}
