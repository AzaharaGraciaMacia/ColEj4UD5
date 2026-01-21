import java.util.Scanner;

public class Coche {

    private int numBastidor;
    private String marca;
    public enum Color {
        blanco,
        rojo,
        azul,
        verde
    }
    public enum Combustion {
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
    public static Coche factoriaCoche(Scanner sc) {

        System.out.println("Introduce el numero de Bastidor: ");
        int numBastidor = leerEnteroSeguro(sc);

        System.out.println("Introduce la Marca: ");
        String marca = sc.next();

        System.out.println("Selecciones color (1-BLANCO, 2-ROJO, 3-AZUL, 4-VERDE)");
        int opcionColor = leerEnteroSeguro(sc);
        Color color = Color.values()[opcionColor-1];

        System.out.print("Elija opción de motor:(1-ELECTRICO, 2-HIBRIDO, 3-GASOIL, 4-GASOLINA) ");
        int opcionComb = leerEnteroSeguro(sc);
        Combustion combustion = Combustion.values()[opcionComb - 1];

        Coche coche = new Coche(numBastidor,marca,color,combustion);
        System.out.println("Coche creado correctamente.");
        return coche;
    }
    private static int leerEnteroSeguro(Scanner sc) {
        Boolean esCorrecto =false;
        int valor=0;
        while (!esCorrecto) {
            //comprobamos si viene un entero
            if(sc.hasNextInt()){
                String linea = sc.nextLine();
                valor= Integer.parseInt(linea.trim());
                esCorrecto=true;
            }
            else{
                System.out.println("Introduce un entero");
                sc.nextLine();
            }
        }
        return valor;
    }
}
