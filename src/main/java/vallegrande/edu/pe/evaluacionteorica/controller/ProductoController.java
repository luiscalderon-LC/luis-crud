package vallegrande.edu.pe.evaluacionteorica.controller;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;
import vallegrande.edu.pe.evaluacionteorica.model.Conexion;
import vallegrande.edu.pe.evaluacionteorica.model.Producto;
import vallegrande.edu.pe.evaluacionteorica.model.ProductoDAO;
import vallegrande.edu.pe.evaluacionteorica.view.ProductoView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;

public class ProductoController {

    private ProductoView vista;
    private ProductoDAO dao;

    public ProductoController(ProductoView vista) {
        this.vista = vista;
        this.dao = new ProductoDAO();

        listar();

        vista.btnRegistrar.addActionListener(e -> registrar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnBuscar.addActionListener(e -> buscar());
        vista.btnListar.addActionListener(e -> listar());
        vista.btnReporte.addActionListener(e -> verReporte());
        vista.btnPDF.addActionListener(e -> exportarPDF());

        vista.tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                seleccionarFila();
            }
        });
    }

    private String obtenerRutaReporte() throws Exception {
        URL recurso = getClass().getResource("/reportes/Producto.jasper");

        if (recurso == null) {
            throw new Exception("No se encontró el archivo Producto.jasper en src/main/resources/reportes/");
        }

        return recurso.getPath();
    }

    private void registrar() {
        try {
            Producto p = new Producto(
                    vista.txtNombre.getText(),
                    vista.txtCategoria.getText(),
                    Double.parseDouble(vista.txtPrecio.getText()),
                    Integer.parseInt(vista.txtStock.getText())
            );

            if (dao.registrar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto registrado");
                limpiar();
                listar();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Complete correctamente los campos");
        }
    }

    private void modificar() {
        try {
            Producto p = new Producto(
                    Integer.parseInt(vista.txtId.getText()),
                    vista.txtNombre.getText(),
                    vista.txtCategoria.getText(),
                    Double.parseDouble(vista.txtPrecio.getText()),
                    Integer.parseInt(vista.txtStock.getText())
            );

            if (dao.modificar(p)) {
                JOptionPane.showMessageDialog(vista, "Producto modificado");
                limpiar();
                listar();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto");
        }
    }

    private void eliminar() {
        try {
            int id = Integer.parseInt(vista.txtId.getText());

            int confirmar = JOptionPane.showConfirmDialog(
                    vista,
                    "¿Deseas eliminar este producto?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmar == JOptionPane.YES_OPTION) {
                if (dao.eliminar(id)) {
                    JOptionPane.showMessageDialog(vista, "Producto eliminado");
                    limpiar();
                    listar();
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto");
        }
    }

    private void listar() {
        mostrarDatos(dao.listar());
    }

    private void buscar() {
        String texto = vista.txtBuscar.getText();
        mostrarDatos(dao.buscar(texto));
    }

    private void mostrarDatos(List<Producto> lista) {
        DefaultTableModel modelo = vista.modelo;
        modelo.setRowCount(0);

        for (Producto p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNombre(),
                    p.getCategoria(),
                    p.getPrecio(),
                    p.getStock()
            });
        }
    }

    private void seleccionarFila() {
        int fila = vista.tablaProductos.getSelectedRow();

        if (fila >= 0) {
            vista.txtId.setText(vista.tablaProductos.getValueAt(fila, 0).toString());
            vista.txtNombre.setText(vista.tablaProductos.getValueAt(fila, 1).toString());
            vista.txtCategoria.setText(vista.tablaProductos.getValueAt(fila, 2).toString());
            vista.txtPrecio.setText(vista.tablaProductos.getValueAt(fila, 3).toString());
            vista.txtStock.setText(vista.tablaProductos.getValueAt(fila, 4).toString());
        }
    }

    private void limpiar() {
        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtCategoria.setText("");
        vista.txtPrecio.setText("");
        vista.txtStock.setText("");
    }

    private void verReporte() {
        try {
            Connection con = Conexion.conectar();

            String ruta = "src/main/resources/reportes/Producto.jasper";

            JasperPrint print = JasperFillManager.fillReport(
                    ruta,
                    new HashMap<>(),
                    con
            );

            JasperViewer.viewReport(print, false);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al mostrar reporte: " + e.getMessage());
        }
    }
    private void exportarPDF() {
        try {
            Connection con = Conexion.conectar();

            String ruta = "src/main/resources/reportes/Producto.jasper";

            JasperPrint print = JasperFillManager.fillReport(
                    ruta,
                    new HashMap<>(),
                    con
            );

            JasperExportManager.exportReportToPdfFile(print, "ReporteProductos.pdf");

            JOptionPane.showMessageDialog(vista, "PDF exportado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al exportar PDF: " + e.getMessage());
        }
    }
}