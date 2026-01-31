import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        while (true) {
            String opcion = pedirTexto(
                    "MENU\n" +
                    "1. Agregar estudiante\n" +
                    "2. Ver estudiantes\n" +
                    "3. Buscar estudiante por ID/CC\n" +
                    "4. Salir\n\n" +
                    "Elige una opcion:",
                    "Menu - ArrayList"
            );
            if (opcion == null) {
                return;
            }

            switch (opcion.trim()) {
                case "1":
                    agregarEstudiante(estudiantes);
                    break;
                case "2":
                    mostrarEstudiantes(estudiantes);
                    break;
                case "3":
                    buscarEstudiante(estudiantes);
                    break;
                case "4":
                    return;
                default:
                    mostrar("Opcion invalida. Usa 1, 2, 3 o 4.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void agregarEstudiante(ArrayList<Estudiante> estudiantes) {
        String id = pedirTexto("Ingresa el ID o CC del estudiante:", "Agregar estudiante");
        if (id == null) {
            return;
        }
        id = id.trim();
        if (id.isEmpty()) {
            mostrar("ID/CC vacio. No se agrego.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (buscarPorId(estudiantes, id) != null) {
            mostrar("Ya existe un estudiante con ese ID/CC.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nombre = pedirTexto("Ingresa el nombre del estudiante:", "Agregar estudiante");
        if (nombre == null) {
            return;
        }
        nombre = nombre.trim();
        if (nombre.isEmpty()) {
            mostrar("Nombre vacio. No se agrego.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!nombre.matches("[A-Za-z ]+")) {
            mostrar("Solo se permiten letras y espacios.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Double promedio = pedirDouble("Ingresa el promedio (numero decimal):", "Agregar estudiante");
        if (promedio == null) {
            return;
        }

        estudiantes.add(new Estudiante(id, nombre, promedio));
        mostrar("Estudiante agregado: " + nombre + " (ID/CC: " + id + ")", "Listo", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void mostrarEstudiantes(ArrayList<Estudiante> estudiantes) {
        if (estudiantes.isEmpty()) {
            mostrar("No hay estudiantes registrados.", "Lista de estudiantes", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder lista = new StringBuilder("Estudiantes:\n");
        for (int i = 0; i < estudiantes.size(); i++) {
            Estudiante e = estudiantes.get(i);
            lista.append(i + 1)
                    .append(". ")
                    .append(e.nombre)
                    .append(" | ID/CC: ")
                    .append(e.id)
                    .append(" | Promedio: ")
                    .append(e.promedio)
                    .append("\n");
        }
        mostrar(lista.toString(), "Lista de estudiantes", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void buscarEstudiante(ArrayList<Estudiante> estudiantes) {
        String id = pedirTexto("Ingresa el ID/CC a buscar:", "Buscar estudiante");
        if (id == null) {
            return;
        }
        id = id.trim();
        if (id.isEmpty()) {
            mostrar("ID/CC vacio.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Estudiante e = buscarPorId(estudiantes, id);
        if (e == null) {
            mostrar("No existe estudiante con ese ID/CC.", "Resultado", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        mostrar(
                "Nombre: " + e.nombre + "\n" +
                "ID/CC: " + e.id + "\n" +
                "Promedio: " + e.promedio,
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private static Estudiante buscarPorId(ArrayList<Estudiante> estudiantes, String id) {
        String normalizado = id.trim().toLowerCase();
        for (Estudiante e : estudiantes) {
            if (e.id.trim().toLowerCase().equals(normalizado)) {
                return e;
            }
        }
        return null;
    }

    private static String pedirTexto(String mensaje, String titulo) {
        return JOptionPane.showInputDialog(null, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
    }

    private static Double pedirDouble(String mensaje, String titulo) {
        String entrada = pedirTexto(mensaje, titulo);
        if (entrada == null) {
            return null;
        }
        entrada = entrada.trim();
        if (entrada.isEmpty()) {
            mostrar("Promedio vacio. No se agrego.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        try {
            return Double.parseDouble(entrada);
        } catch (NumberFormatException ex) {
            mostrar("Promedio invalido. Debe ser un numero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    private static void mostrar(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(null, mensaje, titulo, tipo);
    }

    private static class Estudiante {
        private final String id;
        private final String nombre;
        private final double promedio;

        private Estudiante(String id, String nombre, double promedio) {
            this.id = id;
            this.nombre = nombre;
            this.promedio = promedio;
        }
    }
}
