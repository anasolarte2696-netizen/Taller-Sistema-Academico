package com.uniajc.vista;

import java.awt.Color;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

import com.uniajc.Modelo.Materia;
import com.uniajc.controlador.ControladorMateria;

public class VistaMateria extends JPanel {
    private JTextField txtBuscar;
    private JButton btnBuscar, btnLimpiar;
    private JButton btnRegistrar, btnEditar, btnEliminar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ControladorMateria controlador;

    public VistaMateria() {
        setLayout(null);
        setBackground(new Color(245, 245, 245));

        controlador = new ControladorMateria();

        
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(30, 30, 60, 25);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(90, 30, 200, 25);
        add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(300, 30, 100, 25);
        btnBuscar.setBackground(new Color(0, 102, 204));
        btnBuscar.setForeground(Color.WHITE);
        add(btnBuscar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(410, 30, 100, 25);
        btnLimpiar.setBackground(new Color(128, 128, 128));
        btnLimpiar.setForeground(Color.WHITE);
        add(btnLimpiar);

        
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Créditos"}, 0);
        tabla = new JTable(modeloTabla);
        tabla.getTableHeader().setBackground(new Color(0, 102, 204));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(30, 70, 720, 350);
        add(scrollPane);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(150, 440, 120, 35);
        btnRegistrar.setBackground(new Color(0, 153, 76));
        btnRegistrar.setForeground(Color.WHITE);
        add(btnRegistrar);

        btnEditar = new JButton("Editar");
        btnEditar.setBounds(290, 440, 120, 35);
        btnEditar.setBackground(new Color(0, 102, 204));
        btnEditar.setForeground(Color.WHITE);
        add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(430, 440, 120, 35);
        btnEliminar.setBackground(new Color(204, 0, 0));
        btnEliminar.setForeground(Color.WHITE);
        add(btnEliminar);

        btnBuscar.addActionListener(e -> {
            modeloTabla.setRowCount(0);
            String criterio = txtBuscar.getText().trim();
            List<Materia> lista = criterio.isEmpty()
                    ? controlador.obtenerMaterias()
                    : controlador.buscarPorNombre(criterio);
            mostrarMaterias(lista);
        });

        btnLimpiar.addActionListener(e -> {
            txtBuscar.setText("");
            modeloTabla.setRowCount(0);
            actualizarTabla();
        });

        btnRegistrar.addActionListener(e -> mostrarDialogoRegistro(false));

        btnEditar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una materia en la tabla.");
                return;
            }
            mostrarDialogoRegistro(true);
        });

        btnEliminar.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una materia en la tabla.");
                return;
            }
            try {
                int id = (int) modeloTabla.getValueAt(fila, 0);
                controlador.eliminarMateria(id);
                JOptionPane.showMessageDialog(this, "Materia eliminada correctamente.");
                actualizarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "" + ex.getMessage());
            }
        });

        actualizarTabla();
    }

    // 🔹 Ventana flotante para registrar/editar
    private void mostrarDialogoRegistro(boolean esEdicion) {
        JDialog dialogo = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this),
                esEdicion ? "Editar Materia" : "Registrar Materia", true);
        dialogo.setSize(400, 250);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 30, 100, 25);
        dialogo.add(lblId);
        JTextField txtId = new JTextField();
        txtId.setBounds(140, 30, 200, 25);
        dialogo.add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 70, 100, 25);
        dialogo.add(lblNombre);
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(140, 70, 200, 25);
        dialogo.add(txtNombre);

        JLabel lblCreditos = new JLabel("Créditos:");
        lblCreditos.setBounds(30, 110, 100, 25);
        dialogo.add(lblCreditos);
        JTextField txtCreditos = new JTextField();
        txtCreditos.setBounds(140, 110, 200, 25);
        dialogo.add(txtCreditos);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(80, 160, 100, 30);
        btnGuardar.setBackground(new Color(0, 153, 76));
        btnGuardar.setForeground(Color.WHITE);
        dialogo.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 160, 100, 30);
        btnCancelar.setBackground(new Color(204, 0, 0));
        btnCancelar.setForeground(Color.WHITE);
        dialogo.add(btnCancelar);

        if (esEdicion) {
            int fila = tabla.getSelectedRow();
            txtId.setText(String.valueOf(modeloTabla.getValueAt(fila, 0)));
            txtNombre.setText((String) modeloTabla.getValueAt(fila, 1));
            txtCreditos.setText(String.valueOf(modeloTabla.getValueAt(fila, 2)));
        }

       
        btnGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                int creditos = Integer.parseInt(txtCreditos.getText());
                if (esEdicion) {
                    controlador.actualizarMateria(id, txtNombre.getText(), creditos);
                    JOptionPane.showMessageDialog(this, "Materia actualizada correctamente.");
                } else {
                    controlador.crearMateria(id, txtNombre.getText(), creditos);
                    JOptionPane.showMessageDialog(this, "Materia registrada correctamente.");
                }
                actualizarTabla();
                dialogo.dispose();
            } catch (Exception ex) {
                if (ex.getCause() instanceof SQLIntegrityConstraintViolationException) {
                    JOptionPane.showMessageDialog(this, "Error: El ID ya está registrado.");
                } else {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        btnCancelar.addActionListener(e -> dialogo.dispose());

        dialogo.setVisible(true);
    }

    public void mostrarMaterias(List<Materia> lista) {
        modeloTabla.setRowCount(0);
        for (Materia m : lista) {
            modeloTabla.addRow(new Object[]{
                    m.getId_materia(),
                    m.getNombre_materia(),
                    m.getCreditos()
            });
        }
    }

    private void actualizarTabla() {
        mostrarMaterias(controlador.obtenerMaterias());
    }
}