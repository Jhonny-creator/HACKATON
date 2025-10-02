import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class TareasGUI extends JFrame {
    private GestorTareas gestorTareas;
    private JTextArea tareaArea;

    public TareasGUI() {
        gestorTareas = new GestorTareas();
        setTitle("Gestor de Tareas");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Área de texto para mostrar las tareas
        tareaArea = new JTextArea();
        tareaArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(tareaArea);
        panel.add(scroll, BorderLayout.CENTER);

        // Panel de botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1));

        // Botones
        JButton agregarPila = new JButton("Agregar a Pila");
        JButton agregarCola = new JButton("Agregar a Cola");
        JButton eliminarPila = new JButton("Eliminar de Pila");
        JButton eliminarCola = new JButton("Eliminar de Cola");
        JButton buscarTarea = new JButton("Buscar Tarea");

        buttonPanel.add(agregarPila);
        buttonPanel.add(agregarCola);
        buttonPanel.add(eliminarPila);
        buttonPanel.add(eliminarCola);
        buttonPanel.add(buscarTarea);

        panel.add(buttonPanel, BorderLayout.WEST);
        add(panel);

        // Acción de agregar tarea a la pila
        agregarPila.addActionListener(e -> {
            String descripcion = JOptionPane.showInputDialog("Descripción de la tarea:");
            if (descripcion != null && !descripcion.trim().isEmpty()) {
                gestorTareas.agregarTareaPila(new Tarea(descripcion));
                actualizarArea();
            }
        });

        // Acción de agregar tarea a la cola
        agregarCola.addActionListener(e -> {
            String descripcion = JOptionPane.showInputDialog("Descripción de la tarea:");
            if (descripcion != null && !descripcion.trim().isEmpty()) {
                gestorTareas.agregarTareaCola(new Tarea(descripcion));
                actualizarArea();
            }
        });

        // Acción de eliminar tarea de la pila
        eliminarPila.addActionListener(e -> {
            try {
                Tarea tareaEliminada = gestorTareas.eliminarTareaPila();
                JOptionPane.showMessageDialog(this, "Tarea eliminada: " + tareaEliminada);
                actualizarArea();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Acción de eliminar tarea de la cola
        eliminarCola.addActionListener(e -> {
            try {
                Tarea tareaEliminada = gestorTareas.eliminarTareaCola();
                JOptionPane.showMessageDialog(this, "Tarea eliminada: " + tareaEliminada);
                actualizarArea();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Acción de buscar tarea
        buscarTarea.addActionListener(e -> {
            String descripcion = JOptionPane.showInputDialog("Descripción de la tarea a buscar:");
            Optional<Tarea> tareaEncontrada = gestorTareas.buscarTarea(descripcion);
            if (tareaEncontrada.isPresent()) {
                JOptionPane.showMessageDialog(this, "Tarea encontrada: " + tareaEncontrada.get());
            } else {
                JOptionPane.showMessageDialog(this, "Tarea no encontrada.");
            }
        });
    }

    private void actualizarArea() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tareas en Pila:\n");
        for (Tarea t : gestorTareas.getPilaTareas()) {
            sb.append(t.getDescripcion()).append("\n");
        }
        sb.append("\nTareas en Cola:\n");
        for (Tarea t : gestorTareas.getColaTareas()) {
            sb.append(t.getDescripcion()).append("\n");
        }
        tareaArea.setText(sb.toString());
    }
}
