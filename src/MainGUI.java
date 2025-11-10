import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class MainGUI extends JFrame {

    // Modelo y componentes principales
    private DefaultTableModel modeloTabla;
    private JTable tablaAlumnos;
    private JTextField txtNombre, txtApellido, txtEdad, txtCarrera, txtBuscar;
    private JButton btnAgregar, btnActualizar, btnEliminar, btnLimpiar, btnBuscar, btnMostrarTodos;

    public MainGUI() {
        setTitle("Gestión de Alumnos - Swing");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Paneles principales ---
        add(crearPanelTitulo(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelFormulario(), BorderLayout.EAST);
        add(crearPanelInferior(), BorderLayout.SOUTH);

        // Cierre correcto
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    // --------------------- PANEL SUPERIOR ---------------------
    private JPanel crearPanelTitulo() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(52, 73, 94));
        JLabel lblTitulo = new JLabel("Sistema de Gestión de Alumnos");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(lblTitulo);
        return panel;
    }

    // --------------------- PANEL CENTRAL (TABLA) ---------------------
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columnas = {"ID", "Nombre", "Apellido", "Edad", "Carrera"};
        modeloTabla = new DefaultTableModel(columnas, 0);

        // Datos de ejemplo
        modeloTabla.addRow(new Object[]{1, "Juan", "Pérez", 21, "Informática"});
        modeloTabla.addRow(new Object[]{2, "Ana", "López", 22, "Derecho"});

        tablaAlumnos = new JTable(modeloTabla);
        tablaAlumnos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaAlumnos.setRowHeight(25);

        // Evento: clic sobre una fila
        tablaAlumnos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tablaAlumnos.getSelectedRow();
                if (fila != -1) {
                    txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtApellido.setText(modeloTabla.getValueAt(fila, 2).toString());
                    txtEdad.setText(modeloTabla.getValueAt(fila, 3).toString());
                    txtCarrera.setText(modeloTabla.getValueAt(fila, 4).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tablaAlumnos);
        panel.add(scroll, BorderLayout.CENTER);
        panel.setBorder(BorderFactory.createTitledBorder("Listado de alumnos"));

        return panel;
    }

    // --------------------- PANEL DERECHO (FORMULARIO) ---------------------
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Datos del Alumno"));
        panel.setPreferredSize(new Dimension(250, 0));

        // Campos
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(15);
        panel.add(txtNombre);

        panel.add(new JLabel("Apellido:"));
        txtApellido = new JTextField(15);
        panel.add(txtApellido);

        panel.add(new JLabel("Edad:"));
        txtEdad = new JTextField(15);
        panel.add(txtEdad);

        panel.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField(15);
        panel.add(txtCarrera);

        panel.add(Box.createRigidArea(new Dimension(0, 15)));

        // Botones
        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panel.add(btnAgregar);
        panel.add(btnActualizar);
        panel.add(btnEliminar);
        panel.add(btnLimpiar);

        // Eventos de botones
        registrarEventosFormulario();

        return panel;
    }

    // --------------------- PANEL INFERIOR (ACCIÓN GENERAL) ---------------------
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        panel.add(new JLabel("Buscar por nombre:"));
        txtBuscar = new JTextField(10);
        panel.add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnMostrarTodos = new JButton("Mostrar todos");

        panel.add(btnBuscar);
        panel.add(btnMostrarTodos);

        // Eventos
        btnBuscar.addActionListener(e -> buscar());
        btnMostrarTodos.addActionListener(e -> mostrarTodos());

        return panel;
    }

    // --------------------- EVENTOS DEL FORMULARIO ---------------------
    private void registrarEventosFormulario() {

        // Botón Agregar
        btnAgregar.addActionListener(e -> {
            if (validarCampos()) {
                int id = modeloTabla.getRowCount() + 1;
                Object[] fila = {
                        id,
                        txtNombre.getText(),
                        txtApellido.getText(),
                        txtEdad.getText(),
                        txtCarrera.getText()
                };
                modeloTabla.addRow(fila);
                limpiarCampos();
                JOptionPane.showMessageDialog(this, "Alumno agregado correctamente.");
            }
        });

        // Botón Actualizar
        btnActualizar.addActionListener(e -> {
            int fila = tablaAlumnos.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un alumno para actualizar.");
                return;
            }
            if (validarCampos()) {
                modeloTabla.setValueAt(txtNombre.getText(), fila, 1);
                modeloTabla.setValueAt(txtApellido.getText(), fila, 2);
                modeloTabla.setValueAt(txtEdad.getText(), fila, 3);
                modeloTabla.setValueAt(txtCarrera.getText(), fila, 4);
                JOptionPane.showMessageDialog(this, "Alumno actualizado correctamente.");
                limpiarCampos();
            }
        });

        // Botón Eliminar
        btnEliminar.addActionListener(e -> {
            int fila = tablaAlumnos.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un alumno para eliminar.");
                return;
            }
            modeloTabla.removeRow(fila);
            JOptionPane.showMessageDialog(this, "Alumno eliminado.");
            limpiarCampos();
        });

        // Botón Limpiar
        btnLimpiar.addActionListener(e -> limpiarCampos());
    }

    // --------------------- FUNCIONES AUXILIARES ---------------------
    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() ||
                txtApellido.getText().trim().isEmpty() ||
                txtEdad.getText().trim().isEmpty() ||
                txtCarrera.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            int edad = Integer.parseInt(txtEdad.getText().trim());
            if (edad < 1 || edad > 120) {
                JOptionPane.showMessageDialog(this, "La edad debe ser entre 1 y 120.", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese una edad válida.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtCarrera.setText("");
        tablaAlumnos.clearSelection();
    }

    private void buscar() {
        String termino = txtBuscar.getText().trim().toLowerCase();
        if (termino.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre para buscar.");
            return;
        }

        boolean encontrado = false;
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String nombre = modeloTabla.getValueAt(i, 1).toString().toLowerCase();
            if (nombre.contains(termino)) {
                tablaAlumnos.setRowSelectionInterval(i, i);
                tablaAlumnos.scrollRectToVisible(tablaAlumnos.getCellRect(i, 0, true));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(this, "No se encontró ningún alumno con ese nombre.");
        }
    }

    private void mostrarTodos() {
        tablaAlumnos.clearSelection();
        txtBuscar.setText("");
    }

    // --------------------- MÉTODO MAIN ---------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}