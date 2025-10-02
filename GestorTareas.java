import java.util.*;

public class GestorTareas {
    private Stack<Tarea> pilaTareas;  // Pila de tareas
    private Queue<Tarea> colaTareas;  // Cola de tareas

    public GestorTareas() {
        pilaTareas = new Stack<>();
        colaTareas = new LinkedList<>();
    }

    // Añadir tarea a la pila
    public void agregarTareaPila(Tarea tarea) {
        pilaTareas.push(tarea);
    }

    // Añadir tarea a la cola
    public void agregarTareaCola(Tarea tarea) {
        colaTareas.add(tarea);
    }

    // Eliminar tarea de la pila
    public Tarea eliminarTareaPila() throws Exception {
        if (pilaTareas.isEmpty()) {
            throw new Exception("No hay tareas en la pila.");
        }
        return pilaTareas.pop();
    }

    // Eliminar tarea de la cola
    public Tarea eliminarTareaCola() throws Exception {
        if (colaTareas.isEmpty()) {
            throw new Exception("No hay tareas en la cola.");
        }
        return colaTareas.poll();
    }

    // Buscar tarea por descripción
    public Optional<Tarea> buscarTarea(String descripcion) {
        return pilaTareas.stream()
                          .filter(t -> t.getDescripcion().equals(descripcion))
                          .findFirst()
                          .or(() -> colaTareas.stream().filter(t -> t.getDescripcion().equals(descripcion)).findFirst());
    }

    public Stack<Tarea> getPilaTareas() {
        return pilaTareas;
    }

    public Queue<Tarea> getColaTareas() {
        return colaTareas;
    }
}
