package com.uniajc.vista;

import java.awt.Color;
import java.sql.SQLIntegrityConstraintViolationException;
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

import com.uniajc.Modelo.Docente;
import com.uniajc.Modelo.Grupo;
import com.uniajc.Modelo.Materia;
import com.uniajc.controlador.ControladorDocente;
import com.uniajc.controlador.ControladorGrupo;
import com.uniajc.controlador.ControladorMateria;

public class VistaGrupo extends JPanel {

    private JTextField txtBuscar;

    private JButton btnBuscar;
    private JButton btnLimpiar;
    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ControladorGrupo controlador;
    private ControladorMateria controladorMateria;
    private ControladorDocente controladorDocente;

    public VistaGrupo() {

        setLayout(null);
        setBackground(new Color(245, 245, 245));

        controlador = new ControladorGrupo();
        controladorMateria = new ControladorMateria();
        controladorDocente = new ControladorDocente();

        // BUSCAR
        JLabel lblBuscar = new JLabel("Buscar (ID):");
        lblBuscar.setBounds(30, 30, 100, 25);
        add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(130, 30, 180, 25);
        add(txtBuscar);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(320, 30, 100, 25);
        btnBuscar.setBackground(new Color(0, 102, 204));
        btnBuscar.setForeground(Color.WHITE);
        add(btnBuscar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(430, 30, 100, 25);
        btnLimpiar.setBackground(Color.GRAY);
        btnLimpiar.setForeground(Color.WHITE);
        add(btnLimpiar);

        
        modeloTabla = new DefaultTableModel(
                new String[]{"ID", "Materia", "Docente", "Aula", "Horario"},
                0
        );

        tabla = new JTable(modeloTabla);

        tabla.getTableHeader().setBackground(new Color(0, 102, 204));
        tabla.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBounds(30, 70, 720, 330);
        add(scrollPane);

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(120, 430, 120, 35);
        btnRegistrar.setBackground(new Color(0, 153, 76));
        btnRegistrar.setForeground(Color.WHITE);
        add(btnRegistrar);

        btnEditar = new JButton("Editar");
        btnEditar.setBounds(280, 430, 120, 35);
        btnEditar.setBackground(new Color(0, 102, 204));
        btnEditar.setForeground(Color.WHITE);
        add(btnEditar);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(440, 430, 120, 35);
        btnEliminar.setBackground(new Color(204, 0, 0));
        btnEliminar.setForeground(Color.WHITE);
        add(btnEliminar);

        
        btnBuscar.addActionListener(e -> {

            String criterio = txtBuscar.getText().trim();

            if (criterio.isEmpty()) {

                actualizarTabla();

            } else {

                try {

                    int id = Integer.parseInt(criterio);

                    mostrarGrupos(
                            controlador.buscarPorId(id)
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            this,
                            "El ID debe ser numérico."
                    );
                }
            }
        });

        
        btnLimpiar.addActionListener(e -> {

            txtBuscar.setText("");

            actualizarTabla();
        });

        
        btnRegistrar.addActionListener(e -> {

            mostrarDialogoRegistro(false);
        });

        btnEditar.addActionListener(e -> {

            int fila = tabla.getSelectedRow();

            if (fila == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un grupo."
                );

                return;
            }

            mostrarDialogoRegistro(true);
        });

       
        btnEliminar.addActionListener(e -> {

            int fila = tabla.getSelectedRow();

            if (fila == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Selecciona un grupo."
                );

                return;
            }

            try {

                int id = (int) modeloTabla.getValueAt(fila, 0);

                controlador.eliminarGrupo(id);

                JOptionPane.showMessageDialog(
                        this,
                        "Grupo eliminado correctamente."
                );

                actualizarTabla();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error: " + ex.getMessage()
                );
            }
        });

        actualizarTabla();
    }

    private void mostrarDialogoRegistro(boolean esEdicion) {

        JDialog dialogo = new JDialog(
                (JFrame) SwingUtilities.getWindowAncestor(this),
                esEdicion ? "Editar Grupo" : "Registrar Grupo",
                true
        );

        dialogo.setSize(500, 400);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(null);

        
        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 30, 100, 25);
        dialogo.add(lblId);

        JTextField txtId = new JTextField();
        txtId.setBounds(140, 30, 300, 25);
        dialogo.add(txtId);

        
        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(30, 70, 100, 25);
        dialogo.add(lblMateria);

        JComboBox<String> comboMateria = new JComboBox<>();

        for (Materia m : controladorMateria.obtenerMaterias()) {

            comboMateria.addItem(
                    m.getId_materia() + " - " + m.getNombre_materia()
            );
        }

        comboMateria.setBounds(140, 70, 300, 25);
        dialogo.add(comboMateria);

        
        JLabel lblDocente = new JLabel("Docente:");
        lblDocente.setBounds(30, 110, 100, 25);
        dialogo.add(lblDocente);

        JComboBox<String> comboDocente = new JComboBox<>();

        for (Docente d : controladorDocente.obtenerDocentes()) {

            comboDocente.addItem(
                    d.getId_docente() + " - " + d.getNombre()
            );
        }

        comboDocente.setBounds(140, 110, 300, 25);
        dialogo.add(comboDocente);

        
        JLabel lblAula = new JLabel("Aula:");
        lblAula.setBounds(30, 150, 100, 25);
        dialogo.add(lblAula);

        JTextField txtAula = new JTextField();
        txtAula.setBounds(140, 150, 300, 25);
        dialogo.add(txtAula);

        
        JLabel lblHorario = new JLabel("Horario:");
        lblHorario.setBounds(30, 190, 100, 25);
        dialogo.add(lblHorario);

        JTextField txtHorario = new JTextField();
        txtHorario.setBounds(140, 190, 300, 25);
        dialogo.add(txtHorario);

        
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(140, 260, 120, 35);
        btnGuardar.setBackground(new Color(0, 153, 76));
        btnGuardar.setForeground(Color.WHITE);
        dialogo.add(btnGuardar);

        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(280, 260, 120, 35);
        btnCancelar.setBackground(new Color(204, 0, 0));
        btnCancelar.setForeground(Color.WHITE);
        dialogo.add(btnCancelar);

        
        if (esEdicion) {

            int fila = tabla.getSelectedRow();

            txtId.setText(
                    String.valueOf(modeloTabla.getValueAt(fila, 0))
            );

            txtAula.setText(
                    modeloTabla.getValueAt(fila, 3).toString()
            );

            txtHorario.setText(
                    modeloTabla.getValueAt(fila, 4).toString()
            );

            txtId.setEnabled(false);
        }

        
        btnGuardar.addActionListener(e -> {

            try {

                int id = Integer.parseInt(txtId.getText());

                int idMateria = Integer.parseInt(
                        comboMateria.getSelectedItem()
                                .toString()
                                .split(" - ")[0]
                );

                int idDocente = Integer.parseInt(
                        comboDocente.getSelectedItem()
                                .toString()
                                .split(" - ")[0]
                );

                String aula = txtAula.getText();
                String horario = txtHorario.getText();

                if (esEdicion) {

                    controlador.actualizarGrupo(
                            id,
                            idMateria,
                            idDocente,
                            aula,
                            horario
                    );

                    JOptionPane.showMessageDialog(
                            this,
                            "Grupo actualizado correctamente."
                    );

                } else {

                    controlador.crearGrupo(
                            id,
                            idMateria,
                            idDocente,
                            aula,
                            horario
                    );

                    JOptionPane.showMessageDialog(
                            this,
                            "Grupo registrado correctamente."
                    );
                }

                actualizarTabla();

                dialogo.dispose();

            } catch (SQLIntegrityConstraintViolationException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "El ID ya existe."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error: " + ex.getMessage()
                );

                ex.printStackTrace();
            }
        });

        
        btnCancelar.addActionListener(e -> {

            dialogo.dispose();
        });

        dialogo.setVisible(true);
    }

    
    public void mostrarGrupos(List<Grupo> lista) {

        modeloTabla.setRowCount(0);

        for (Grupo g : lista) {

            modeloTabla.addRow(new Object[]{
                    g.getId_grupo(),
                    g.getId_materia() + " - " + obtenerNombreMateria(g.getId_materia()),
                    g.getId_docente() + " - " + obtenerNombreDocente(g.getId_docente()),
                    g.getAula(),
                    g.getHorario()
            });
        }
    }

    
    private void actualizarTabla() {

        mostrarGrupos(
                controlador.obtenerGrupos()
        );
    }

    
    private String obtenerNombreMateria(int idMateria) {

        for (Materia m : controladorMateria.obtenerMaterias()) {

            if (m.getId_materia() == idMateria) {

                return m.getNombre_materia();
            }
        }

        return "N/A";
    }

    
    private String obtenerNombreDocente(int idDocente) {

        for (Docente d : controladorDocente.obtenerDocentes()) {

            if (d.getId_docente() == idDocente) {

                return d.getNombre();
            }
        }

        return "N/A";
    }
}