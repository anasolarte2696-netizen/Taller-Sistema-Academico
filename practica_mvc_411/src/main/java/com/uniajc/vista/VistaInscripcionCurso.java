package com.uniajc.vista;

import java.awt.Color;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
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

import com.uniajc.Modelo.Estudiante;
import com.uniajc.Modelo.Grupo;
import com.uniajc.Modelo.InscripcionCurso;
import com.uniajc.controlador.ControladorEstudiante;
import com.uniajc.controlador.ControladorGrupo;
import com.uniajc.controlador.ControladorInscripcionCurso;

public class VistaInscripcionCurso extends JPanel {

    private JTextField txtBuscar;

    private JButton btnBuscar;
    private JButton btnLimpiar;

    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ControladorInscripcionCurso controlador;
    private ControladorEstudiante controladorEstudiante;
    private ControladorGrupo controladorGrupo;

    public VistaInscripcionCurso() {

        setLayout(null);
        setBackground(new Color(245, 245, 245));

        controlador = new ControladorInscripcionCurso();
        controladorEstudiante = new ControladorEstudiante();
        controladorGrupo = new ControladorGrupo();

        // BUSCAR
        JLabel lblBuscar = new JLabel("Buscar ID Estudiante:");
        lblBuscar.setBounds(30, 30, 150, 25);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(180, 30, 180, 25);
        add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(370, 30, 100, 25);
        btnBuscar.setBackground(new Color(0, 102, 204));
        btnBuscar.setForeground(Color.WHITE);
        add(btnBuscar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(480, 30, 100, 25);
        btnLimpiar.setBackground(new Color(128, 128, 128));
        btnLimpiar.setForeground(Color.WHITE);
        add(btnLimpiar);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new String[]{
                        "ID",
                        "ID Estudiante",
                        "ID Grupo",
                        "Nota Final",
                        "Estado"
                }, 0);

        tabla = new JTable(modeloTabla);

        tabla.getTableHeader().setBackground(new Color(0, 102, 204));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(30, 70, 720, 350);

        add(scrollPane);

        
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(120, 450, 120, 35);
        btnRegistrar.setBackground(new Color(0, 153, 76));
        btnRegistrar.setForeground(Color.WHITE);
        add(btnRegistrar);

        btnEditar = new JButton("Editar Nota");
        btnEditar.setBounds(270, 450, 120, 35);
        btnEditar.setBackground(new Color(0, 102, 204));
        btnEditar.setForeground(Color.WHITE);
        add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(420, 450, 120, 35);
        btnEliminar.setBackground(new Color(204, 0, 0));
        btnEliminar.setForeground(Color.WHITE);
        add(btnEliminar);

        
        btnBuscar.addActionListener(e -> {

            try {

                int idEstudiante =
                        Integer.parseInt(txtBuscar.getText());

                mostrarInscripciones(
                        controlador.buscarPorEstudiante(idEstudiante));

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Ingrese un ID válido.");
            }
        });

        
        btnLimpiar.addActionListener(e -> {

            txtBuscar.setText("");

            actualizarTabla();
        });

        btnRegistrar.addActionListener(e ->
                mostrarDialogoRegistro());

        
        btnEditar.addActionListener(e ->
                mostrarDialogoEditar());

        
        btnEliminar.addActionListener(e -> {

            int fila = tabla.getSelectedRow();

            if (fila == -1) {

                JOptionPane.showMessageDialog(this,
                        "Seleccione una inscripción.");

                return;
            }

            try {

                int id =
                        (int) modeloTabla.getValueAt(fila, 0);

                controlador.eliminarInscripcion(id);

                JOptionPane.showMessageDialog(this,
                        "Inscripción eliminada.");

                actualizarTabla();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        actualizarTabla();
    }

    
    private void mostrarDialogoRegistro() {

        JDialog dialogo = new JDialog(
                (JFrame) SwingUtilities.getWindowAncestor(this),
                "Registrar Inscripción",
                true);

        dialogo.setSize(500, 320);
        dialogo.setLayout(null);
        dialogo.setLocationRelativeTo(this);

        
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 30, 100, 25);
        dialogo.add(lblId);

        JTextField txtId = new JTextField();
        txtId.setBounds(150, 30, 250, 25);
        dialogo.add(txtId);

       
        JLabel lblEstudiante =
                new JLabel("Estudiante:");

        lblEstudiante.setBounds(30, 80, 100, 25);
        dialogo.add(lblEstudiante);

        JComboBox<String> comboEstudiante =
                new JComboBox<>();

        List<Estudiante> estudiantes =
                controladorEstudiante.obtenerEstudiantes();

        for (Estudiante e : estudiantes) {

            comboEstudiante.addItem(
                    e.getId_estudiante()
                            + " - "
                            + e.getNombre());
        }

        comboEstudiante.setBounds(150, 80, 250, 25);
        dialogo.add(comboEstudiante);

        // GRUPO
        JLabel lblGrupo = new JLabel("Grupo:");
        lblGrupo.setBounds(30, 130, 100, 25);
        dialogo.add(lblGrupo);

        JComboBox<String> comboGrupo =
                new JComboBox<>();

        List<Grupo> grupos =
                controladorGrupo.obtenerGrupos();

        for (Grupo g : grupos) {

            comboGrupo.addItem(
                    String.valueOf(g.getId_grupo()));
        }

        comboGrupo.setBounds(150, 130, 250, 25);
        dialogo.add(comboGrupo);

        // BOTON GUARDAR
        JButton btnGuardar =
                new JButton("Guardar");

        btnGuardar.setBounds(120, 220, 100, 30);
        btnGuardar.setBackground(new Color(0, 153, 76));
        btnGuardar.setForeground(Color.WHITE);
        dialogo.add(btnGuardar);

        
        JButton btnCancelar =
                new JButton("Cancelar");

        btnCancelar.setBounds(250, 220, 100, 30);
        btnCancelar.setBackground(new Color(204, 0, 0));
        btnCancelar.setForeground(Color.WHITE);
        dialogo.add(btnCancelar);

        btnGuardar.addActionListener(e -> {

            try {

                int id =
                        Integer.parseInt(txtId.getText());

                int idEstudiante =
                        Integer.parseInt(
                                comboEstudiante
                                        .getSelectedItem()
                                        .toString()
                                        .split(" - ")[0]);

                int idGrupo =
                        Integer.parseInt(
                                comboGrupo
                                        .getSelectedItem()
                                        .toString());

                controlador.crearInscripcion(
                        id,
                        idEstudiante,
                        idGrupo);

                JOptionPane.showMessageDialog(this,
                        "Inscripción registrada correctamente.");

                actualizarTabla();

                dialogo.dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        
        btnCancelar.addActionListener(e ->
                dialogo.dispose());

        dialogo.setVisible(true);
    }

    
    private void mostrarDialogoEditar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(this,
                    "Seleccione una inscripción.");

            return;
        }

        String nota =
                JOptionPane.showInputDialog(
                        this,
                        "Ingrese la nota final:");

        try {

            int id =
                    (int) modeloTabla.getValueAt(fila, 0);

            float notaFinal =
                    Float.parseFloat(nota);

            controlador.actualizarNota(
                    id,
                    notaFinal);

            JOptionPane.showMessageDialog(this,
                    "Nota actualizada correctamente.");

            actualizarTabla();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

   
    public void mostrarInscripciones(
            List<InscripcionCurso> lista) {

        modeloTabla.setRowCount(0);

        for (InscripcionCurso i : lista) {

            modeloTabla.addRow(new Object[]{

                    i.getId_inscripcion(),
                    i.getId_estudiante(),
                    i.getId_grupo(),
                    i.getNota_final(),
                    i.getEstado()
            });
        }
    }

    private void actualizarTabla() {

        mostrarInscripciones(
                controlador.obtenerInscripciones());
    }
}