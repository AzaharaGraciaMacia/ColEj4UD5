import java.awt.*;
import java.util.Scanner;

public class Concesionario {
    private String nombre;
    private Coche[] cochesDisponibles =null;
    private static Scanner sc = new Scanner(System.in);
    public Concesionario(String nombre, int totalCoches) {
        this.nombre = nombre;
        this.cochesDisponibles = new Coche[totalCoches];
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Coche[] getCochesDisponibles() {
        return cochesDisponibles;
    }

    public void setCochesDisponibles(Coche[] cochesDisponibles) {
        this.cochesDisponibles = cochesDisponibles;
    }

    public Coche[] leerCoche() {

        for (int i=0;i<this.cochesDisponibles.length;i++){
            System.out.println("Introduce el coche "+(i+1)+":");
            String coche = sc.next();
            this.cochesDisponibles[i]= Coche.factoriaCoche(coche,sc);

        }

        return this.cochesDisponibles;
    }
    public void mostrarCoche(int numeroCoche) {
        if (this.cochesDisponibles[numeroCoche-1]!=null&&(numeroCoche-1)<this.cochesDisponibles.length) {
        System.out.println("La información solicitada del coche: ");
        Coche.mostrarInformacion(this.cochesDisponibles[numeroCoche-1]);
        } else {
            System.out.println("No existe el coche con el numero "+numeroCoche);
        }
    }
    public boolean buscarPorBastidor (int bastidor) {
        boolean X = false;
        for(Coche i:this.cochesDisponibles) {
           if(i.getNumBastidor() == bastidor){
                X = true;
           }else {
                X = false;
           }
        }
        return X;
    }
    public void sustituirCoche(Coche coche, int posicion) {
        if(this.cochesDisponibles[posicion-1]!=null&&posicion-1<this.cochesDisponibles.length){
            this.cochesDisponibles[posicion-1]=coche;
        }else {
            System.out.println("No existe el coche con el numero "+posicion);
        }
    }
    public static void abrirMenu() {
        System.out.println("SELECCIONE UNA OPCIÓN DEL MENÚ (Introduzca número):");
        System.out.println("1. Crea concesionario");
        System.out.println("2. Leer Coches");
        System.out.println("3. Mostrar Coches");
        System.out.println("4. Buscar por bastidor");
        System.out.println("5. Sustituir coche");
        System.out.println("6. Salir");
    }

    public static void main(String[] args) {
        int opcion = 0;
        abrirMenu();
        opcion = sc.nextInt();
        while (opcion != 6) {
        switch (opcion) {
            case 1:
                System.out.println("Introduce el nombre del concesionario:");
                String nombre = sc.next();
                System.out.println("Introduce el número de coches disponibles:");
                int totalCoches = sc.nextInt();
                this.nombre=nombre;
                this.cochesDisponibles= new Coche[totalCoches];
                abrirMenu();
                opcion = sc.nextInt();
            case 2:
                System.out.println("Introduce los coches: ");
                this.leerCoche();
                abrirMenu();
                opcion = sc.nextInt();

            case 3:
                System.out.println("Introduce el número de coche:");
                int numCoche = sc.nextInt();
                this.mostrarCoche(numCoche);
                abrirMenu();
                opcion = sc.nextInt();
            case 4:
                System.out.println("Introduce el número de bastidor: ");
                int numBastidor = sc.nextInt();
                this.buscarPorBastidor(numBastidor);
                abrirMenu();
                opcion = sc.nextInt();
            case 5:
                System.out.println("Introduce la marca del coche: ");
                String marca = sc.next();
                System.out.println("Introduce el número de bastidor: ");
                int numBastidor2 = sc.nextInt();
                System.out.println("Introduce el color (rojo, blanco, azul, verde):");
                String color = sc.next();
                Coche.Color color2 = Coche.Color.valueOf(color);
                System.out.println("Introduce el tipo de combustion (electrico,hibrido,gasoil,gasolina):");
                String combustion = sc.next();
                Coche.Combustion combustion2= Coche.Combustion.valueOf(combustion);
                Coche miCoche = new Coche(numBastidor2, marca, color2, combustion2);
                System.out.println("Introduce la posicion del coche: ");
                int posicion = sc.nextInt();
                this.sustituirCoche(miCoche, posicion);
                abrirMenu();
                opcion = sc.nextInt();
            case 6:
                System.out.println("Hasta la próxima!");

            default:
                System.out.println("ERROR, vuelva a intentarlo");
                abrirMenu();
                opcion = sc.nextInt();

        }
    }
        sc.close();
}

}