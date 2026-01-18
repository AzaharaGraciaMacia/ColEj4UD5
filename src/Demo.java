public class Demo {
    public static void main(String[] args) {
        System.out.println("Número de argumentos: " + args.length);
        int suma =0;
        for(int i = 0; i < args.length; i++){
            Integer a = Integer.parseInt(args[i]);
            suma +=a;
        }
        System.out.println("Suma: " + suma);
    }
}
