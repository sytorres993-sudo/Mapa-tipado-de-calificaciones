import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Crear un Map<String, Double> para almacenar nombres y calificaciones
        Map<String, Double> calificaciones = new HashMap<>();

        // Agregar cinco entradas
        calificaciones.put("Juan", 85.5);
        calificaciones.put("María", 92.0);
        calificaciones.put("Carlos", 78.5);
        calificaciones.put("Ana", 88.0);
        calificaciones.put("Pedro", 95.5);

        // Recorrer el mapa con entrySet y mostrar cada nombre con su nota
        System.out.println("=== Calificaciones del Grupo ===");
        for (Map.Entry<String, Double> entry : calificaciones.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Calcular el promedio del grupo
        double suma = 0;
        for (Double nota : calificaciones.values()) {
            suma += nota;
        }
        double promedio = suma / calificaciones.size();

        // Mostrar el promedio
        System.out.println("\n=== Estadísticas ===");
        System.out.println("Total de estudiantes: " + calificaciones.size());
        System.out.println("Promedio del grupo: " + String.format("%.2f", promedio));
    }
}
