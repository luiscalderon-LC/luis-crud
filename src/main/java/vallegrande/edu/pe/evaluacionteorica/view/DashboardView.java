package vallegrande.edu.pe.evaluacionteorica.view;

import javax.swing.*;

public class DashboardView extends JFrame {

    public JButton btnProductos;
    public JButton btnReportes;
    public JButton btnCerrarSesion;

    public DashboardView() {
        setTitle("Dashboard - ValleTech");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblTitulo = new JLabel("Menú Principal");
        lblTitulo.setBounds(145, 30, 150, 30);
        add(lblTitulo);

        btnProductos = new JButton("Gestión de Productos");
        btnProductos.setBounds(100, 80, 200, 35);
        add(btnProductos);

        btnReportes = new JButton("Reportes");
        btnReportes.setBounds(100, 130, 200, 35);
        add(btnReportes);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBounds(100, 180, 200, 35);
        add(btnCerrarSesion);
    }
}