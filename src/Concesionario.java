import java.util.Scanner;

public class Concesionario {
    private String nombre;
    private Coche[] cochesDisponibles =null;
    private static Scanner sc = new Scanner(System.in);
    public Concesionario(String nombre, int totalCoches) {
        this.nombre = nombre;
        Coche[] cochesDisp = new Coche[totalCoches];
        this.cochesDisponibles = cochesDisp;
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
    public void mostrarCoche(Coche coche) {
        System.out.println("La información solicitada del coche: ");
        Coche.mostrarInformacion(coche);
    }
    public static void main(String[] args) {
        Concesionario Renault = new Concesionario("Renault",2);
        Renault.leerCoche();
        Renault.mostrarCoche(Renault.cochesDisponibles[0]);
        sc.close();
}

}