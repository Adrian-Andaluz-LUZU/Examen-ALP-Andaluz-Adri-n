
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    // Constructor
    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    // Obtener la lista de estudiantes
    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    // Registrar un estudiante evitando codigos duplicados
    public boolean registrarEstudiante(Estudiante estudiante) {

        if (buscarPorCodigo(estudiante.getCodigo()) != null) {
            return false;
        }

        estudiantes.add(estudiante);
        return true;
    }

    // Buscar estudiante por codigo
    public Estudiante buscarPorCodigo(String codigo) {

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.getCodigo().equalsIgnoreCase(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    // Listar todos los estudiantes
    public void listarEstudiantes() {

        if (estudiantes.isEmpty()) {
            System.out.println("No existen estudiantes registrados.");
            return;
        }

        System.out.println("\n===== LISTADO DE ESTUDIANTES =====");

        for (Estudiante estudiante : estudiantes) {
            mostrarEstudiante(estudiante);
        }
    }

    // Mostrar informacion de un estudiante
    public void mostrarEstudiante(Estudiante estudiante) {

        System.out.println("--------------------------------");
        System.out.println("Codigo: " + estudiante.getCodigo());
        System.out.println("Nombre: " + estudiante.getNombre());

        System.out.print("Notas: ");

        for (int nota : estudiante.getNotas()) {
            System.out.print(nota + " ");
        }

        System.out.println();
        System.out.printf("Promedio: %.2f%n",
                estudiante.calcularPromedio());

        System.out.println("Nota maxima: "
                + estudiante.obtenerNotaMaxima());

        System.out.println("Nota minima: "
                + estudiante.obtenerNotaMinima());

        System.out.println("Estado: "
                + estudiante.obtenerEstado());
    }

    // Generar reporte academico
    public void generarReporte() {

        if (estudiantes.isEmpty()) {
            System.out.println(
                    "No se puede generar el reporte: lista vacia.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        int reprobados = 0;

        double sumaPromedios = 0;

        Estudiante mayor = estudiantes.get(0);
        Estudiante menor = estudiantes.get(0);

        // Recorrer estudiantes y calcular indicadores
        for (Estudiante estudiante : estudiantes) {

            double promedio = estudiante.calcularPromedio();

            sumaPromedios += promedio;

            if (estudiante.obtenerEstado().equals("APROBADO")) {
                aprobados++;
            } else {
                reprobados++;
            }

            if (promedio > mayor.calcularPromedio()) {
                mayor = estudiante;
            }

            if (promedio < menor.calcularPromedio()) {
                menor = estudiante;
            }
        }

        double promedioGeneral = sumaPromedios / total;

        double porcentajeAprobados =
                (double) aprobados / total * 100;

        System.out.println("\n===== REPORTE ACADEMICO =====");

        System.out.println("Total de estudiantes: " + total);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);

        System.out.printf("Promedio general: %.2f%n",
                promedioGeneral);

        System.out.printf("Porcentaje de aprobados: %.2f%%%n",
                porcentajeAprobados);

        System.out.println("\nESTUDIANTE CON MAYOR PROMEDIO:");
        mostrarEstudiante(mayor);

        System.out.println("\nESTUDIANTE CON MENOR PROMEDIO:");
        mostrarEstudiante(menor);

        // Estudiantes con promedio inferior al general
        System.out.println(
                "\nESTUDIANTES BAJO EL PROMEDIO GENERAL:");

        boolean existen = false;

        for (Estudiante estudiante : estudiantes) {

            if (estudiante.calcularPromedio() < promedioGeneral) {
                mostrarEstudiante(estudiante);
                existen = true;
            }
        }

        if (!existen) {
            System.out.println("Ninguno.");
        }

        // Ordenar de mayor a menor promedio
        ArrayList<Estudiante> ordenados =
                new ArrayList<>(estudiantes);

        Collections.sort(ordenados,
                Comparator.comparingDouble(
                        Estudiante::calcularPromedio
                ).reversed());

        System.out.println("\nRANKING ACADEMICO:");

        for (Estudiante estudiante : ordenados) {
            System.out.printf("%s - %s - %.2f%n",
                    estudiante.getCodigo(),
                    estudiante.getNombre(),
                    estudiante.calcularPromedio());
        }
    }
}
