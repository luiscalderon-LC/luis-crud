package vallegrande.edu.pe.evaluacionteorica.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ProductoView extends JFrame {

    public JTextField txtId;
    public JTextField txtNombre;
    public JTextField txtCategoria;
    public JTextField txtPrecio;
    public JTextField txtStock;
    public JTextField txtBuscar;

    public JButton btnRegistrar;
    public JButton btnModificar;
    public JButton btnEliminar;
    public JButton btnBuscar;
    public JButton btnListar;
    public JButton btnReporte;
    public JButton btnPDF;

    public JTable tablaProductos;
    public DefaultTableModel modelo;

    public ProductoView() {
        setTitle("Gestión de Productos");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("CRUD de Productos");
        lblTitulo.setBounds(350, 10, 200, 30);
        add(lblTitulo);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 50, 80, 25);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(120, 50, 150, 25);
        txtId.setEnabled(false);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 90, 80, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(120, 90, 150, 25);
        add(txtNombre);

        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(30, 130, 80, 25);
        add(lblCategoria);

        txtCategoria = new JTextField();
        txtCategoria.setBounds(120, 130, 150, 25);
        add(txtCategoria);

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(30, 170, 80, 25);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(120, 170, 150, 25);
        add(txtPrecio);

        JLabel lblStock = new JLabel("Stock:");
        lblStock.setBounds(30, 210, 80, 25);
        add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(120, 210, 150, 25);
        add(txtStock);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(300, 50, 120, 30);
        add(btnRegistrar);

        btnModificar = new JButton("Modificar");
        btnModificar.setBounds(300, 90, 120, 30);
        add(btnModificar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(300, 130, 120, 30);
        add(btnEliminar);

        btnListar = new JButton("Listar");
        btnListar.setBounds(300, 170, 120, 30);
        add(btnListar);

        btnReporte = new JButton("Ver Reporte");
        btnReporte.setBounds(450, 50, 130, 30);
        add(btnReporte);

        btnPDF = new JButton("Exportar PDF");
        btnPDF.setBounds(450, 90, 130, 30);
        add(btnPDF);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(30, 260, 80, 25);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(120, 260, 200, 25);
        add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(340, 260, 100, 25);
        add(btnBuscar);

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Categoría");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        tablaProductos = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.setBounds(30, 310, 780, 180);
        add(scroll);
    }
}