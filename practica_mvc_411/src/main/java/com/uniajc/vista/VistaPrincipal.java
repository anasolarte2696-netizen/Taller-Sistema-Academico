package com.uniajc.vista;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;

public class VistaPrincipal extends JFrame implements ActionListener {

    private static final String PANEL_BIENVENIDA = "BIENVENIDA";
    private static final String PANEL_ESTUDIANTE = "PANEL_ESTUDIANTE";
    private static final String PANEL_DOCENTE = "PANEL_DOCENTE";
    private static final String PANEL_MATERIA = "PANEL_MATERIA";
    private static final String PANEL_GRUPO = "PANEL_GRUPO";
    private static final String PANEL_INSCRIPCION = "PANEL_INSCRIPCION";
    private static final String PANEL_SETTINGS = "PANEL_SETTINGS";

    private CardLayout cardLayout;
    private JPanel panelContenedor;

    private JMenuItem menuItemInicio;
    private JMenuItem menuItemEstudiante;
    private JMenuItem menuItemDocente;
    private JMenuItem menuItemMateria;
    private JMenuItem menuItemGrupo;
    private JMenuItem menuItemInscripcion;
    private JMenuItem menuItemSalir;
    private JMenuItem menuItemSettings;

    private VistaEstudiante vistaEstudiante;
    private JPanel panelBienvenida;
    private VistaDocente vistaDocente;
    private VistaMateria vistaMateria;
    private VistaGrupo vistaGrupo;
    private VistaInscripcionCurso vistaInscripcion;

    public VistaPrincipal() {
        configurarLookAndFeel();
        initComponents();
    }

    private void configurarLookAndFeel() {
        Color colorPrimario = new Color(41, 128, 185);

        UIManager.put("Label.font", new FontUIResource("Segoe UI", Font.PLAIN, 12));
        UIManager.put("Button.font", new FontUIResource("Segoe UI", Font.BOLD, 12));
        UIManager.put("TextField.font", new FontUIResource("Segoe UI", Font.PLAIN, 12));
        UIManager.put("Table.font", new FontUIResource("Segoe UI", Font.PLAIN, 11));
        UIManager.put("Menu.font", new FontUIResource("Segoe UI", Font.PLAIN, 12));
        UIManager.put("MenuItem.font", new FontUIResource("Segoe UI", Font.PLAIN, 12));

        UIManager.put("Button.background", colorPrimario);
        UIManager.put("Button.foreground", Color.WHITE);
    }

    private void initComponents() {
        setTitle("Sistema de Gestión Académica - UNIAJC");
        setSize(1024, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        panelContenedor = new JPanel(cardLayout);
        panelContenedor.setBackground(new Color(236, 240, 241));

        panelBienvenida = crearPanelBienvenida();
        vistaEstudiante = new VistaEstudiante();
        vistaDocente = new VistaDocente();
        vistaMateria = new VistaMateria();
        vistaGrupo = new VistaGrupo();
        vistaInscripcion = new VistaInscripcionCurso();
    

        panelContenedor.add(panelBienvenida, PANEL_BIENVENIDA);
        panelContenedor.add(vistaEstudiante, PANEL_ESTUDIANTE);
        panelContenedor.add(vistaDocente, PANEL_DOCENTE);
        panelContenedor.add(vistaMateria, PANEL_MATERIA);
        panelContenedor.add(vistaGrupo, PANEL_GRUPO);
        panelContenedor.add(vistaInscripcion, PANEL_INSCRIPCION);
        panelContenedor.add(crearPanelVacio("Configuración del Sistema"), PANEL_SETTINGS);

        setJMenuBar(configurarMenu());
        add(panelContenedor);
        cardLayout.show(panelContenedor, PANEL_BIENVENIDA);
    }

    private JPanel crearPanelBienvenida() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(236, 240, 241));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel titulo = new JLabel("Sistema de Gestión Académica");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(new Color(41, 128, 185));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(titulo, gbc);

        gbc.gridy++;
        JLabel subtitulo = new JLabel("UNIAJC - Universidad Antonio José Camacho");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitulo.setForeground(new Color(127, 140, 141));
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(subtitulo, gbc);

        gbc.gridy++;
        JLabel version = new JLabel("Versión 1.0 - Práctica MVC");
        version.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        version.setForeground(new Color(149, 165, 166));
        version.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(version, gbc);

        return panel;
    }

    private JPanel crearPanelVacio(String mensaje) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(236, 240, 241));

        JLabel label = new JLabel(mensaje);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        label.setForeground(new Color(149, 165, 166));
        panel.add(label);

        return panel;
    }

    private JMenuBar configurarMenu() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(41, 128, 185));

        Color colorMenuItem = new Color(52, 73, 94);

        JMenu menuInicio = new JMenu("Inicio");
        menuInicio.setForeground(Color.WHITE);
        menuInicio.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemInicio = new JMenuItem("Inicio");
        menuItemInicio.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemInicio.setBackground(colorMenuItem);
        menuItemInicio.setForeground(Color.WHITE);
        menuItemInicio.addActionListener(this);
        menuInicio.add(menuItemInicio);

        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setForeground(Color.WHITE);
        menuArchivo.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemSettings = new JMenuItem("Configuración");
        menuItemSettings.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemSettings.setBackground(colorMenuItem);
        menuItemSettings.setForeground(Color.WHITE);
        menuItemSettings.addActionListener(this);
        menuArchivo.add(menuItemSettings);

        menuItemSalir = new JMenuItem("Salir");
        menuItemSalir.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemSalir.setBackground(colorMenuItem);
        menuItemSalir.setForeground(Color.WHITE);
        menuItemSalir.addActionListener(this);
        menuArchivo.add(menuItemSalir);

        JMenu menuEstudiante = new JMenu("Estudiante");
        menuEstudiante.setForeground(Color.WHITE);
        menuEstudiante.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemEstudiante = new JMenuItem("Gestión de Estudiantes");
        menuItemEstudiante.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemEstudiante.setBackground(colorMenuItem);
        menuItemEstudiante.setForeground(Color.WHITE);
        menuItemEstudiante.addActionListener(this);
        menuEstudiante.add(menuItemEstudiante);

        
        JMenu menuDocente = new JMenu("Docente");
        menuDocente.setForeground(Color.WHITE);
        menuDocente.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemDocente = new JMenuItem("Gestión de Docentes");
        menuItemDocente.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemDocente.setBackground(colorMenuItem);
        menuItemDocente.setForeground(Color.WHITE);
        menuItemDocente.addActionListener(this);
        menuDocente.add(menuItemDocente);

        
        JMenu menuMateria = new JMenu("Materia");
        menuMateria.setForeground(Color.WHITE);
        menuMateria.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemMateria = new JMenuItem("Gestión de Materias");
        menuItemMateria.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemMateria.setBackground(colorMenuItem);
        menuItemMateria.setForeground(Color.WHITE);
        menuItemMateria.addActionListener(this);
        menuMateria.add(menuItemMateria);

       
        JMenu menuGrupo = new JMenu("Grupo");
        menuGrupo.setForeground(Color.WHITE);
        menuGrupo.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemGrupo = new JMenuItem("Gestión de Grupos");
        menuItemGrupo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemGrupo.setBackground(colorMenuItem);
        menuItemGrupo.setForeground(Color.WHITE);
        menuItemGrupo.addActionListener(this);
        menuGrupo.add(menuItemGrupo);

        JMenu menuInscripcion = new JMenu("Inscripción");
        menuInscripcion.setForeground(Color.WHITE);
        menuInscripcion.setFont(new Font("Segoe UI", Font.BOLD, 12));

        menuItemInscripcion = new JMenuItem("Gestión de Inscripciones");
        menuItemInscripcion.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        menuItemInscripcion.setBackground(colorMenuItem);
        menuItemInscripcion.setForeground(Color.WHITE);
        menuItemInscripcion.addActionListener(this);
        menuInscripcion.add(menuItemInscripcion);

        
        menuBar.add(menuInicio);
        menuBar.add(menuArchivo);
        menuBar.add(menuEstudiante);
        menuBar.add(menuDocente);
        menuBar.add(menuMateria);
        menuBar.add(menuGrupo);
        menuBar.add(menuInscripcion);

        return menuBar;  
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == menuItemInicio) {
            cardLayout.show(panelContenedor, PANEL_BIENVENIDA);
        } else if (fuente == menuItemEstudiante) {
            cardLayout.show(panelContenedor, PANEL_ESTUDIANTE);
        } else if (fuente == menuItemDocente) {
            cardLayout.show(panelContenedor, PANEL_DOCENTE);
        } else if (fuente == menuItemMateria) {
            cardLayout.show(panelContenedor, PANEL_MATERIA);
        } else if (fuente == menuItemGrupo) {
            cardLayout.show(panelContenedor, PANEL_GRUPO);
        } else if (fuente == menuItemInscripcion) {
            cardLayout.show(panelContenedor, PANEL_INSCRIPCION);
        } else if (fuente == menuItemSettings) {
            cardLayout.show(panelContenedor, PANEL_SETTINGS);
        } else if (fuente == menuItemSalir) {
            System.exit(0);
        }
    }
}