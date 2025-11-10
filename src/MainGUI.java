import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * Ventana gráfica conectada al EstudianteDAO
 * Reproduce el menú JDBC pero con Swing
 */
public class MainGUI extends JFrame {

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    private DefaultTableModel modelo;
    private JTable tabla;
    private JTextField txtNombre, txtApellido, txtEdad, txtCarrera, txtBuscar;

    public MainGUI() {
        setTitle("Sistema de Gestión de Estudiantes - Swing + JDBC");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));

        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearTabla(), BorderLayout.CENTER);
        add(crearFormulario(), BorderLayout.EAST);
        add(crearPanelBusqueda(), BorderLayout.SOUTH);

        cargarTabla();
        setVisible(true);
    }

    // ---------- Panel superior ----------
    private JPanel crearEncabezado() {
        JPanel p = new JPanel();
        p.setBackground(new Color(52, 73, 94));
        JLabel lbl = new JLabel("Sistema de Gestión de Estudiantes");
        lbl.setFont(new Font("Arial", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);
        p.add(lbl);
        return p;
    }

    // ---------- Tabla central ----------
    private JScrollPane crearTabla() {
        String[] columnas = {"ID","Nombre","Apellido","Edad","Carrera"};
        modelo = new DefaultTableModel(columnas,0){
            public boolean isCellEditable(int r,int c){return false;}
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int f = tabla.getSelectedRow();
                if(f!=-1){
                    txtNombre.setText(modelo.getValueAt(f,1).toString());
                    txtApellido.setText(modelo.getValueAt(f,2).toString());
                    txtEdad.setText(modelo.getValueAt(f,3).toString());
                    txtCarrera.setText(modelo.getValueAt(f,4).toString());
                }
            }
        });
        return new JScrollPane(tabla);
    }

    // ---------- Formulario lateral ----------
    private JPanel crearFormulario() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createTitledBorder("Datos del Estudiante"));
        p.setPreferredSize(new Dimension(260,0));

        txtNombre = crearCampo(p,"Nombre:");
        txtApellido = crearCampo(p,"Apellido:");
        txtEdad = crearCampo(p,"Edad:");
        txtCarrera = crearCampo(p,"Carrera:");

        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        p.add(btnAgregar); p.add(btnActualizar); p.add(btnEliminar); p.add(btnLimpiar);

        btnAgregar.addActionListener(e->agregar());
        btnActualizar.addActionListener(e->actualizar());
        btnEliminar.addActionListener(e->eliminar());
        btnLimpiar.addActionListener(e->limpiar());

        return p;
    }

    private JTextField crearCampo(JPanel panel,String texto){
        panel.add(new JLabel(texto));
        JTextField t=new JTextField(); panel.add(t);
        panel.add(Box.createRigidArea(new Dimension(0,8)));
        return t;
    }

    // ---------- Panel inferior ----------
    private JPanel crearPanelBusqueda(){
        JPanel p=new JPanel(new FlowLayout(FlowLayout.CENTER,10,10));
        p.add(new JLabel("Buscar ID:"));
        txtBuscar=new JTextField(8);
        JButton btnBuscar=new JButton("Buscar");
        JButton btnMostrar=new JButton("Mostrar Todos");
        JButton btnStats=new JButton("Estadísticas");
        p.add(txtBuscar); p.add(btnBuscar); p.add(btnMostrar); p.add(btnStats);

        btnBuscar.addActionListener(e->buscar());
        btnMostrar.addActionListener(e->cargarTabla());
        btnStats.addActionListener(e->estadisticas());

        return p;
    }

    // ---------- Operaciones ----------
    private void cargarTabla(){
        modelo.setRowCount(0);
        List<Estudiante> lista=estudianteDAO.obtenerTodos();
        for(Estudiante e:lista){
            modelo.addRow(new Object[]{e.getId(),e.getNombre(),e.getApellido(),e.getEdad(),e.getCarrera()});
        }
    }

    private void agregar(){
        if(!validar()) return;
        try{
            Estudiante e=new Estudiante(
                    txtNombre.getText().trim(),
                    txtApellido.getText().trim(),
                    Integer.parseInt(txtEdad.getText().trim()),
                    txtCarrera.getText().trim());
            estudianteDAO.crear(e);
            cargarTabla(); limpiar();
            JOptionPane.showMessageDialog(this,"Estudiante agregado.");
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Edad inválida");
        }
    }

    private void actualizar(){
        int fila=tabla.getSelectedRow();
        if(fila==-1){JOptionPane.showMessageDialog(this,"Seleccione un estudiante.");return;}
        if(!validar()) return;
        try{
            int id=(int)modelo.getValueAt(fila,0);
            Estudiante e=new Estudiante(
                    id,
                    txtNombre.getText().trim(),
                    txtApellido.getText().trim(),
                    Integer.parseInt(txtEdad.getText().trim()),
                    txtCarrera.getText().trim());
            estudianteDAO.actualizar(e);
            cargarTabla(); limpiar();
            JOptionPane.showMessageDialog(this,"Estudiante actualizado.");
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Edad inválida");
        }
    }

    private void eliminar(){
        int fila=tabla.getSelectedRow();
        if(fila==-1){JOptionPane.showMessageDialog(this,"Seleccione un estudiante.");return;}
        int id=(int)modelo.getValueAt(fila,0);
        int conf=JOptionPane.showConfirmDialog(this,"¿Eliminar al estudiante ID "+id+"?","Confirmar",
                JOptionPane.YES_NO_OPTION);
        if(conf==JOptionPane.YES_OPTION){
            estudianteDAO.eliminar(id);
            cargarTabla(); limpiar();
        }
    }

    private void buscar(){
        try{
            int id=Integer.parseInt(txtBuscar.getText().trim());
            Estudiante e=estudianteDAO.obtenerPorId(id);
            modelo.setRowCount(0);
            if(e!=null){
                modelo.addRow(new Object[]{e.getId(),e.getNombre(),e.getApellido(),e.getEdad(),e.getCarrera()});
                txtNombre.setText(e.getNombre());
                txtApellido.setText(e.getApellido());
                txtEdad.setText(String.valueOf(e.getEdad()));
                txtCarrera.setText(e.getCarrera());
            }else JOptionPane.showMessageDialog(this,"No se encontró ID "+id);
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"ID inválido");
        }
    }

    private void estadisticas(){
        int total=estudianteDAO.contarEstudiantes();
        JOptionPane.showMessageDialog(this,
                "Total estudiantes registrados: "+total,
                "Estadísticas",JOptionPane.INFORMATION_MESSAGE);
    }

    private boolean validar(){
        if(txtNombre.getText().trim().isEmpty()||
           txtApellido.getText().trim().isEmpty()||
           txtEdad.getText().trim().isEmpty()||
           txtCarrera.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Complete todos los campos.");
            return false;
        }
        return true;
    }

    private void limpiar(){
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtCarrera.setText("");
        tabla.clearSelection();
    }

    // ---------- Main ----------
    public static void main(String[] args){
        SwingUtilities.invokeLater(MainGUI::new);
    }
}