import java.util.*;

public class Implementacion implements Interfaz {

    private Stack<String> tareasPendientes = new Stack<>();
    private Queue<String> tareasCompletadas = new LinkedList<>();

    @Override
    public void agregarTarea(String tarea) {
        tareasPendientes.push(tarea);
        System.out.println("Tarea agregada correctamente.");
    }

    @Override
    public void completarTarea() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        String tarea = tareasPendientes.pop();
        tareasCompletadas.add(tarea);
        System.out.println("Tarea completada: " + tarea);
    }

    @Override
    public void eliminarTarea() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas para eliminar.");
            return;
        }
        System.out.println("Tarea eliminada: " + tareasPendientes.pop());
    }

    @Override
    public void mostrarTareasPendientes() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        System.out.println("Tareas pendientes:");
        for (int i = tareasPendientes.size() - 1; i >= 0; i--) {
            System.out.println("- " + tareasPendientes.get(i));
        }
    }

    @Override
    public void mostrarProximaTarea() {
        if (tareasPendientes.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        System.out.println("Próxima tarea: " + tareasPendientes.peek());
    }
}
