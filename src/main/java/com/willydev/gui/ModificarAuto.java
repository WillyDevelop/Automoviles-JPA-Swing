package com.willydev.gui;

import com.willydev.logica.Automovil;
import com.willydev.logica.Controladora;

import javax.swing.*;

public class ModificarAuto extends JFrame {

    // Instancia de la logica para conectar la interfaz con la DB
    Controladora control = new Controladora();

    Automovil auto = new Automovil();

    // Componentes vinculados al .form
    private JPanel panelPrincipal;
    private JPanel Gui;
    private JPanel Botones;
    private JTextField txtModelo;
    private JTextField txtMarca;
    private JTextField txtColor;
    private JTextField txtMotor;
    private JTextField txtPatente;
    private JTextField txtCantPuertas;
    private JButton modificarButton;
    private JButton limpiarButton;

    //contructor
    public ModificarAuto(int idAuto) {
        // Carga el diseño visual
        setContentPane(panelPrincipal);

        setTitle("Alta de Automóviles - WillyDev");
        // DISPOSE para que al cerrar esta ventana no se cierre toda la app
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Ajusta la ventana al tamaño de los componentes y la centra
        this.pack();
        setLocationRelativeTo(null);

        // Inicializamos la configuracion de los botones
        configurarEventos();

        cargarDatosAuto(idAuto);
    }

    private void cargarDatosAuto(int idAuto) {
        //Busco el auto en la bd
        auto = control.traerAuto(idAuto);
        //Seteo los valores en mi formulario
        txtModelo.setText(auto.getModelo());
        txtMarca.setText(auto.getMarca());
        txtColor.setText(auto.getColor());
        txtMotor.setText(auto.getMotor());
        txtPatente.setText(auto.getPatente());
        txtCantPuertas.setText(String.valueOf(auto.getCantPuertas()));

    }

    private void configurarEventos() {

        //BOTON MODIFICAR
        modificarButton.addActionListener(e -> {
            try {
                // 1. Capturamos los datos de los campos de texto
                String modelo = txtModelo.getText();
                String marca = txtMarca.getText();
                String motor = txtMotor.getText();
                String color = txtColor.getText();
                String patente = txtPatente.getText();
                int cantPuertas = Integer.parseInt(txtCantPuertas.getText());

                // 2. Pasamos los datos a la logica que seria a controladora
                control.modificarAuto(auto, marca, motor, color, patente, modelo,cantPuertas);

                mostrarMensaje("Edicion realizada correctamente","Info","Edicion Exitosa");

                ConsultaAutomovil consul = new ConsultaAutomovil();
                consul.setVisible(true);
                consul.setLocationRelativeTo(null);
                this.dispose();

            } catch (NumberFormatException ex) {
                // Error por si el usuario deja vacío o pone letras en Cantidad de Puertas
                JOptionPane.showMessageDialog(null, "ADVERTTENCIA. En Cantidad de Puertas debe ingresar un numero", "Error de datos", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                // Cualquier otro error de conexión o de JPA
                JOptionPane.showMessageDialog(null, "Ocurrio un error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

    }

    //Metodo para mostrar mensaje al usuario
    public void mostrarMensaje(String mensaje, String tipo, String titulo) {
        JOptionPane optionPane = new JOptionPane(mensaje);
        if (tipo.equals("Info")) {
            optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        } else if (tipo.equals("Error")) {
            optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);
        }

        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }
}