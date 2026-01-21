import java.util.Scanner;

public class Concesionario {
    private String nombre;
    private Coche[] cochesDisponibles;

    public Concesionario(String nombre, int totalCoches) {
        this.nombre = nombre;
        if (totalCoches < 0) totalCoches = 0;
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

    public void leerCoche(Scanner sc) {
        if (cochesDisponibles == null || cochesDisponibles.length == 0) {
            System.out.println("No hay espacio para coches. Crea primero el concesionario con un tamaño > 0.");
        } else {
            for (int i = 0; i < cochesDisponibles.length; i++) {
                System.out.println("Introduce el coche " + (i + 1) + "de " + cochesDisponibles.length + ": ");
                String coche = sc.next();
                cochesDisponibles[i] = Coche.factoriaCoche(sc);
            }
        }
    }

    public void mostrarCoches() {
        if (cochesDisponibles != null && cochesDisponibles.length > 0) {
            System.out.println("La lista de coches disponibles: ");
            for (int i = 0; i < cochesDisponibles.length; i++) {
                if (cochesDisponibles[i] != null) {
                    Coche.mostrarInformacion(cochesDisponibles[i]);
                } else {
                    System.out.println("Posición " + i + ": [VACÍA].");
                }
            }
        } else {
            System.out.println("No hay coches en el concesionario.");
        }
    }

    public Coche buscarPorBastidor(int bastidor) {
        Coche coche = null;
        for (Coche i : cochesDisponibles) {
            if (i != null && i.getNumBastidor() == bastidor) {
                coche = i;
            }
        }
        return coche;
    }

    public void sustituirCoche(Coche coche, int posicion) {
        if (cochesDisponibles != null && posicion - 1 < cochesDisponibles.length && posicion > 0) {
            cochesDisponibles[posicion - 1] = coche;
            System.out.println("Coche sustituido correctamente en la posición " + posicion + ".");
        } else {
            System.out.println("No existe el concesionario o la posición está fuera de rango");
        }
    }

    public static int abrirMenu(Scanner sc) {
        int opcion;
        System.out.println("=== SELECCIONE UNA OPCIÓN DEL MENÚ (Introduzca número): ===");
        System.out.println("1. Crea concesionario");
        System.out.println("2. Leer Coches");
        System.out.println("3. Mostrar Coches");
        System.out.println("4. Buscar por bastidor");
        System.out.println("5. Sustituir coche");
        System.out.println("6. Salir");
        System.out.println("============================");
        System.out.println("Elija una opción: ");
        opcion = leerEnteroSeguro(sc);
        return opcion;
    }

    private static int leerEnteroSeguro(Scanner sc) {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                System.out.print("Valor no válido. Introduce un número entero: ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        Concesionario concesionario = null;
        do {
            opcion = abrirMenu(sc);
            switch (opcion) {
                case 1:
                    System.out.println("Introduce el nombre del concesionario:");
                    String nombre = sc.nextLine();
                    System.out.println("Introduce el número de coches disponibles:");
                    int totalCoches = leerEnteroSeguro(sc);
                    concesionario = new Concesionario(nombre, totalCoches);
                    break;
                case 2:
                    if (concesionario == null)
                        System.out.println("Primero debes crear el concesionario.\n");
                    else {
                        System.out.println("Introduce los coches: ");
                        concesionario.leerCoche(sc);
                    }
                    break;

                case 3:
                    if (concesionario == null)
                        System.out.println("Primero debes crear el concesionario.\n");
                    else
                        concesionario.mostrarCoches();
                    break;
                case 4:
                    if (concesionario == null)
                        System.out.println("Primero debes crear el concesionario.\n");
                    else {
                        System.out.println("Introduce el número de bastidor: ");
                        int numBastidor = leerEnteroSeguro(sc);
                        Coche encontrado = concesionario.buscarPorBastidor(numBastidor);
                        if (encontrado != null)
                            encontrado.mostrarInformacion(encontrado);
                        else
                            System.out.println("No se encontró ningún coche con ese bastidor.");
                    }
                    break;
                case 5:
                    if (concesionario == null) {
                        System.out.println("Primero debes crear el concesionario.\n");
                    } else {
                        System.out.println("Introduca la posicion a modificar: ");
                        int posicion = leerEnteroSeguro(sc);
                        if (posicion > 0 && posicion < concesionario.getCochesDisponibles().length) {
                            System.out.println("Introduce los datos del nuevo coche: ");
                            Coche nuevo = Coche.factoriaCoche(sc);
                            concesionario.sustituirCoche(nuevo, posicion);
                        } else {
                            System.out.println("Posición incorrecta.");
                        }
                    }
                    break;
                case 6:
                    System.out.println("Hasta la próxima!");
                    break;

                default:
                    System.out.println("ERROR, opción no válida, vuelva a intentarlo");
                    break;
            }
        } while (opcion != 6);
        sc.close();
    }

}