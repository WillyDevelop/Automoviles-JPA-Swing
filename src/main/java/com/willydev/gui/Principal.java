package com.willydev.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Principal extends JFrame {
    //componentes de la interfaz vinculadas al .form
    private JPanel panelPrincipal;
    private JPanel Gui;
    private JPanel Botones;
    private JButton altaDeAutomovilesButton;
    private JButton salirButton;
    private JButton consultaEdicionYBajaButton;

    public Principal() {
        // configuramos el contenido de la ventana
        setContentPane(panelPrincipal);

        //configuracion basica de la ventana
        setTitle("Venta de Automoviles - WillyDev");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Ajustamos el tamaño al contenido y centramos
        this.pack();
        setLocationRelativeTo(null);

        //LA LOGICA DE LOS BOTONES

        // Abrir ventana de Alta
        altaDeAutomovilesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                AltaAutomovil alta = new AltaAutomovil();
                alta.setVisible(true);
            }
        });

        //abrir ventana consulta
        consultaEdicionYBajaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ConsultaAutomovil consul  = new ConsultaAutomovil();
                consul.setVisible(true);
            }
        });

        // Boton Salir
        salirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}