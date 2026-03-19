package com.willydev;

import com.willydev.gui.Principal;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        //llamamos y hacemos visible a nuestro GUI
        try {
            // para usar el estilo windows
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        Principal princ = new Principal();
        princ.setVisible(true);
        princ.setLocationRelativeTo(null);
    }
}