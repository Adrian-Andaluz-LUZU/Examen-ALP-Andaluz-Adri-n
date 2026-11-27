
public class Estudiante {

    // Atributos privados
    private String codigo;
    private String nombre;
    private int[] notas;

    // Limite de aprobacion para la variante A
    private static final double LIMITE_APROBACION = 11.0;

    // Constructor
    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas.clone();
    }

    // Metodos getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas.clone();
    }

    // Calcular promedio
    public double calcularPromedio() {
        int suma = 0;

        for (int nota : notas) {
            suma += nota;
        }

        return (double) suma / notas.length;
    }

    // Obtener nota maxima
    public int obtenerNotaMaxima() {
        int maxima = notas[0];

        for (int nota : notas) {
            if (nota > maxima) {
                maxima = nota;
            }
        }

        return maxima;
    }

    // Obtener nota minima
    public int obtenerNotaMinima() {
        int minima = notas[0];

        for (int nota : notas) {
            if (nota < minima) {
                minima = nota;
            }
        }

        return minima;
    }

    // Obtener estado academico
    public String obtenerEstado() {
        if (calcularPromedio() >= LIMITE_APROBACION) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }
}
