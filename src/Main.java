
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static GestionAcademica gestion = new GestionAcademica();

    private static GestorArchivos archivos = new GestorArchivos();

    public static void main(String[] args) {

        // Recuperar estudiantes al iniciar
        ArrayList<Estudiante> recuperados =
                archivos.cargarEstudiantes();

        for (Estudiante estudiante : recuperados) {
            gestion.registrarEstudiante(estudiante);
        }

        int opcion;

        do {
            mostrarMenu();

            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    registrarEstudiante();
                    break;

                case 2:
                    gestion.listarEstudiantes();
                    break;

                case 3:
                    buscarEstudiante();
                    break;

                case 4:
                    gestion.generarReporte();
                    break;

                case 5:
                    guardarRegistros();
                    break;

                case 6:
                    guardarRegistros();
                    System.out.println("Gracias por utilizar AulaLogic.");
                    break;

                default:
                    System.out.println("Opcion incorrecta. Intente nuevamente.");
            }

        } while (opcion != 6);

        sc.close();
    }

    // Mostrar menu principal
    public static void mostrarMenu() {

        System.out.println("\n====================================");
        System.out.println("          SISTEMA AULALOGIC");
        System.out.println("====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("====================================");
    }

    // Leer enteros sin permitir que el programa se caiga
    public static int leerEntero() {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.print("Ingrese un numero entero valido: ");
            }
        }
    }

    // Registrar estudiante
    public static void registrarEstudiante() {

        System.out.println("\n===== REGISTRO DE ESTUDIANTE =====");

        String codigo;

        while (true) {

            System.out.print("Ingrese el codigo: ");
            codigo = sc.nextLine().trim();

            if (codigo.isEmpty() || codigo.contains(";")) {
                System.out.println("Codigo vacio o contiene ';'.");
                continue;
            }

            if (gestion.buscarPorCodigo(codigo) != null) {
                System.out.println("El codigo ya esta registrado.");
                continue;
            }

            break;
        }

        String nombre;

        while (true) {

            System.out.print("Ingrese el nombre completo: ");
            nombre = sc.nextLine().trim();

            if (nombre.isEmpty() || nombre.contains(";")) {
                System.out.println("Nombre vacio o contiene ';'.");
                continue;
            }

            break;
        }

        int[] notas = new int[3];

        for (int i = 0; i < notas.length; i++) {

            while (true) {

                System.out.print("Ingrese la nota " + (i + 1)
                        + " (0-20): ");

                int nota = leerEntero();

                if (nota >= 0 && nota <= 20) {
                    notas[i] = nota;
                    break;
                }

                System.out.println("Nota invalida. Debe estar entre 0 y 20.");
            }
        }

        Estudiante estudiante =
                new Estudiante(codigo, nombre, notas);

        if (gestion.registrarEstudiante(estudiante)) {

            System.out.println("Estudiante registrado correctamente.");

            gestion.mostrarEstudiante(estudiante);

        } else {
            System.out.println("No se pudo registrar el estudiante.");
        }
    }

    // Buscar estudiante
    public static void buscarEstudiante() {

        System.out.println("\n===== BUSCAR ESTUDIANTE =====");

        System.out.print("Ingrese el codigo del estudiante: ");

        String codigo = sc.nextLine().trim();

        Estudiante estudiante = gestion.buscarPorCodigo(codigo);

        if (estudiante != null) {

            System.out.println("Estudiante encontrado:");

            gestion.mostrarEstudiante(estudiante);

        } else {

            System.out.println("No existe un estudiante con ese codigo.");
        }
    }

    // Guardar registros
    public static void guardarRegistros() {

        archivos.guardarEstudiantes(gestion.getEstudiantes());
    }
}
