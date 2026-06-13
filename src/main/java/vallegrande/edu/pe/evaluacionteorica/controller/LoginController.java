package vallegrande.edu.pe.evaluacionteorica.controller;

import vallegrande.edu.pe.evaluacionteorica.model.UsuarioDAO;
import vallegrande.edu.pe.evaluacionteorica.view.DashboardView;
import vallegrande.edu.pe.evaluacionteorica.view.LoginView;
import vallegrande.edu.pe.evaluacionteorica.view.ProductoView;

import javax.swing.*;

public class LoginController {

    private LoginView vista;
    private UsuarioDAO dao;

    public LoginController(LoginView vista) {
        this.vista = vista;
        this.dao = new UsuarioDAO();

        vista.btnIngresar.addActionListener(e -> validarLogin());
    }

    private void validarLogin() {
        String usuario = vista.txtUsuario.getText();
        String contrasena = String.valueOf(vista.txtContrasena.getPassword());

        if (dao.validarUsuario(usuario, contrasena)) {
            JOptionPane.showMessageDialog(vista, "Acceso correcto");

            DashboardView dashboard = new DashboardView();

            dashboard.btnProductos.addActionListener(e -> {
                ProductoView productoView = new ProductoView();
                new ProductoController(productoView);
                productoView.setVisible(true);
            });

            dashboard.btnReportes.addActionListener(e -> {
                ProductoView productoView = new ProductoView();
                new ProductoController(productoView);
                productoView.setVisible(true);
            });

            dashboard.btnCerrarSesion.addActionListener(e -> {
                dashboard.dispose();
                vista.setVisible(true);
            });

            dashboard.setVisible(true);
            vista.dispose();

        } else {
            JOptionPane.showMessageDialog(vista, "Usuario o contraseña incorrectos");
        }
    }
}