package EjerciciosModulo1;

import java.util.Scanner;

public class app {

    static double[] nota1 = new double[100];
    static double[] nota2 = new double[100];
    static double[] nota3 = new double[100];
    static double[] promedio = new double[100];

    public static Scanner sc = new Scanner(System.in);
    public static boolean next = false;

    public static void main(String[] args) throws Exception {
        registro();

        if (next) {
            menu();
        }

    }

    public static void registro() {
        int cuentaReal = 12345;
        int claveReal = 2026;

        boolean loginexitoso = false;
        int intentos = 0;
        int cuentaIngresada, claveIngresada;
        System.out.println("\n");
        System.out.println("SISTEMA REGISTRO ESTUDIANTES LICEO ANTIOQUEÑO...\n");
        do {
            System.out.println("Ingrese numero de ID:");
            cuentaIngresada = sc.nextInt();

            System.out.println("ingrese la clave:");
            claveIngresada = sc.nextInt();

            if (cuentaIngresada == cuentaReal && claveIngresada == claveReal) {
                System.out.println("\n");
                System.out.println("ingresando al sistema...");
                loginexitoso = true;
                next = true;
            } else {
                System.out.println("credenciales incorrectas");
                intentos++;
            }

        } while (!loginexitoso && intentos < 3);// login exitoso==false

        if (intentos == 3) {
            System.out.println("cuenta bloqueada");
        }
        sc.nextLine();
    }

    public static void menu() {

        System.out.println("\n");

        String opcion;

        // Variables del estudiante
        String[] nombre = new String[100];
        int[] docu = new int[100];
        String[] materia = new String[100];
        int[] grado = new int[100];
        int cantidad = 0;

        int totalalaumnos = 0;
        do {

            System.out.println("1. Registrar datos de un estudiante");
            System.out.println("2. Mostrar datos del estudiante actual");
            System.out.println("3. Calcular promedio de notas del estudiante actual");
            System.out.println("4. Salir");
            opcion = sc.nextLine();
            System.out.println("\n");

            switch (opcion) {

                case "1":
                    // Validar cantidad
                    do {
                        System.out.print("Ingrese cantidad de estudiantes: ");
                        cantidad = sc.nextInt();
                        if (cantidad <= 0) {
                            System.out.println("Debe ingresar un valor positivo");
                        }
                    } while (cantidad <= 0);

                    sc.nextLine(); // limpiar buffer

                    for (int i = 1; i <= cantidad; i++) {
                        System.out.println("Alumno :" + i + "\n");
                        System.out.print("Nombre:\n");
                        nombre[totalalaumnos] = sc.nextLine();
                        System.out.print("Documento:\n");
                        docu[totalalaumnos] = sc.nextInt();
                        sc.nextLine(); // limpiar buffer
                        System.out.print("Materia a Calificar:\n");
                        materia[totalalaumnos] = sc.nextLine();
                        System.out.print("Grado academico:\n");
                        grado[totalalaumnos] = sc.nextInt();
                        System.out.println("Ingrese la nota a calificar segun el periodo de la materia:\n");
                        System.out.print("Nota1: ");
                        nota1[totalalaumnos] = Double.parseDouble(sc.next().replace(",", "."));
                        System.out.print("Nota2: ");
                        nota2[totalalaumnos] = Double.parseDouble(sc.next().replace(",", "."));
                        System.out.print("Nota3: ");
                        nota3[totalalaumnos] = Double.parseDouble(sc.next().replace(",", "."));
                        sc.nextLine(); // limpiar buffer
                        System.out.println("\n");

                        totalalaumnos++;
                    }
                    break;

                case "2":
                    // litar datos de alumnos ingresados
                    System.out.println("Listar Datos Estudiantes\n");
                    for (int i = 0; i < totalalaumnos; i++) {

                        System.out.println("Datos Estudiante");
                        System.out.println("Nombre: " + nombre[i]);
                        System.out.println("Documento: " + docu[i]);
                        System.out.println("Materia: " + materia[i]);
                        System.out.println("Grado: " + grado[i]);
                        System.out.println("Notas por periodo: "
                                + nota1[i] + "," + nota2[i] + "," + nota3[i] + "\n");

                    }

                    break;
                // Promedio calificacion por materia
                case "3":
                    promedio(nombre, materia, totalalaumnos);
                    break;

                case "4":
                    System.out.println("Salir del Sistema");
                    break;
                default:
                    System.out.println("Opcion Invalida");
            }

        } while (!opcion.equals("4"));

    }

    public static void promedio(String[] nombre, String[] materia, int totalalaumnos) {

        if (totalalaumnos == 0) {
            System.out.println("No hay estudiantes registrados");
            return;
        }

        int ganan = 0;
        int pierden = 0;
        int habilitan = 0;

        for (int i = 0; i < totalalaumnos; i++) {

            promedio[i] = (nota1[i] + nota2[i] + nota3[i]) / 3;

            System.out.println("Alumno: " + nombre[i]);
            System.out.println("Materia: " + materia[i]);
            System.out.println("Promedio: " + promedio[i]);

            if (promedio[i] >= 3.0 && promedio[i] <= 5.0) {
                System.out.println("Estado: GANA");
                ganan++;
            } else if (promedio[i] < 3.0 && promedio[i] >= 2.0) {
                System.out.println("Estado: HABILITA");
                habilitan++;
            } else {
                System.out.println("Estado: PIERDE");
                pierden++;
            }

            System.out.println("----------------------");
        }

        // RESUMEN FINAL
        System.out.println("\nRESUMEN:");
        System.out.println("Ganan: " + ganan);
        System.out.println("Habilitan: " + habilitan);
        System.out.println("Pierden: " + pierden + "\n");

    }
}
