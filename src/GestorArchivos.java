
import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {

    private final String rutaArchivo = "datos/estudiantes.txt";

    // Guardar todos los estudiantes en el archivo
    public void guardarEstudiantes(ArrayList<Estudiante> estudiantes) {

        File carpeta = new File("datos");

        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(rutaArchivo))) {

            for (Estudiante estudiante : estudiantes) {

                int[] notas = estudiante.getNotas();

                String linea = estudiante.getCodigo() + ";"
                        + estudiante.getNombre() + ";"
                        + notas[0] + ";"
                        + notas[1] + ";"
                        + notas[2];

                bw.write(linea);
                bw.newLine();
            }

            System.out.println("Registros guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    // Recuperar estudiantes desde el archivo
    public ArrayList<Estudiante> cargarEstudiantes() {

        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            System.out.println("No existe un archivo previo. Se iniciara vacio.");
            return estudiantes;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                try {
                    String[] datos = linea.split(";", -1);

                    if (datos.length != 5
                            || datos[0].trim().isEmpty()
                            || datos[1].trim().isEmpty()) {
                        System.out.println("Registro invalido: " + linea);
                        continue;
                    }

                    String codigo = datos[0].trim();
                    String nombre = datos[1].trim();

                    int nota1 = Integer.parseInt(datos[2].trim());
                    int nota2 = Integer.parseInt(datos[3].trim());
                    int nota3 = Integer.parseInt(datos[4].trim());

                    if (codigo.contains(";") || nombre.contains(";")
                            || nota1 < 0 || nota1 > 20
                            || nota2 < 0 || nota2 > 20
                            || nota3 < 0 || nota3 > 20) {
                        System.out.println("Datos fuera de rango: " + linea);
                        continue;
                    }

                    boolean duplicado = false;

                    for (Estudiante e : estudiantes) {
                        if (e.getCodigo().equalsIgnoreCase(codigo)) {
                            duplicado = true;
                            break;
                        }
                    }

                    if (!duplicado) {
                        int[] notas = {nota1, nota2, nota3};

                        Estudiante estudiante =
                                new Estudiante(codigo, nombre, notas);

                        estudiantes.add(estudiante);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Error en las notas: " + linea);
                }
            }

            System.out.println("Estudiantes recuperados: "
                    + estudiantes.size());

        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return estudiantes;
    }
}
