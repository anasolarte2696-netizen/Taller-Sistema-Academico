package com.uniajc;

import javax.swing.SwingUtilities;

import com.uniajc.vista.VistaPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal ventana = new VistaPrincipal();
            ventana.setVisible(true);
        });
    }
}
