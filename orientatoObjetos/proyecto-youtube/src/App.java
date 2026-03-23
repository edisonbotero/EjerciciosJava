import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Titulo");
        String titulo = sc.nextLine();

        System.out.print("Descripcion");
        String descripcion = sc.nextLine();

        System.out.print("Audiencia(T/F)");
        Boolean audiencia = sc.nextBoolean();

    }
}