package com.willydev.gui;

import com.willydev.logica.Controladora;
import javax.swing.*;

public class AltaAutomovil extends JFrame {

    // Instancia de la logica para conectar la interfaz con la DB
    Controladora control = new Controladora();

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
    private JButton agregarButton;
    private JButton limpiarButton;

    public AltaAutomovil() {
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
    }

    private void configurarEventos() {

        //BOTON LIMPIAR
        limpiarButton.addActionListener(e -> {
            limpiarCampos();
        });

        //BOTON AGREGAR
        agregarButton.addActionListener(e -> {
            try {
                // 1. Capturamos los datos de los campos de texto
                String modelo = txtModelo.getText();
                String marca = txtMarca.getText();
                String motor = txtMotor.getText();
                String color = txtColor.getText();
                String patente = txtPatente.getText();
                int cantPuertas = Integer.parseInt(txtCantPuertas.getText());

                // 2. Pasamos los datos a la logica que seria a controladora
                control.AgregarAutomovil(modelo, marca, motor, color, patente, cantPuertas);

                // 3. Si no hubo errores, avisamos al usuario
                JOptionPane.showMessageDialog(null, "Vehiculo guardado con exito", "WillyDev", JOptionPane.INFORMATION_MESSAGE);

                // 4. Limpiamos la pantalla para el siguiente ingreso
                limpiarCampos();

            } catch (NumberFormatException ex) {
                // Error por si el usuario deja vacío o pone letras en Cantidad de Puertas
                JOptionPane.showMessageDialog(null, "ADVERTTENCIA. En Cantidad de Puertas debe ingresar un numero", "Error de datos", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                // Cualquier otro error de conexión o de JPA
                JOptionPane.showMessageDialog(null, "Ocurrio un error al guardar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    //Metodo para limpiar los campos
    private void limpiarCampos() {
        txtModelo.setText("");
        txtMarca.setText("");
        txtColor.setText("");
        txtMotor.setText("");
        txtPatente.setText("");
        txtCantPuertas.setText("");

        // Devolvemos para que se vuelva a escribir desde el principio
        txtModelo.requestFocus();
    }
}