package com.willydev.gui;

import com.willydev.logica.Automovil;
import com.willydev.logica.Controladora;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ConsultaAutomovil extends JFrame {

    //metodo para acceder a la logica de controladora
    Controladora control = new Controladora();

    // Componentes vinculados al .form
    private JPanel panelPrincipal;
    private JPanel borde;
    private JTable tablaAutos;
    private JButton eliminarButton;
    private JButton modificarButton;
    private JPanel Gui;

    //Constructor unico
    public ConsultaAutomovil() {
        setContentPane(panelPrincipal);
        setTitle("Consulta de Automóviles - WillyDev");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        eliminarButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        modificarButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        // Conectamos el evento para que la tabla cargue al abrirse
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowOpened(java.awt.event.WindowEvent e) {
                cargarTabla();
            }
        });

        this.pack();
        setLocationRelativeTo(null);
    }

    // metodo cargar tabla
    private void cargarTabla() {
        //hacemos que la tabla no sea editable
        DefaultTableModel modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        //ponemos titulos a las columnas
        String titulos[] = {"Id", "Modelo", "Marca", "Motor", "Color", "Patente", "Puertas"};
        modeloTabla.setColumnIdentifiers(titulos);

        //traer los autos desde la base de datos
        List<Automovil> listaAutos = control.traerAutomoviles();

        //setear los datos en la tabla
        if (listaAutos != null) {
            for (Automovil auto : listaAutos) {
                Object[] objeto = {auto.getId(), auto.getModelo(), auto.getMarca(),
                        auto.getMotor(), auto.getColor(), auto.getPatente(),
                        auto.getCantPuertas()};

                modeloTabla.addRow(objeto);
            }
        }

        //Asignamos a la tabla de autos
        tablaAutos.setModel(modeloTabla);
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        //Control de que la tabla no este vacio
        if (tablaAutos.getRowCount() > 0) {
            //valido que se haya seleccionado un registro
            if (tablaAutos.getSelectedRow() != -1) {
                //obtener la id del auto que quiero borrar
                int idAuto = Integer.parseInt(String.valueOf(tablaAutos.getValueAt(tablaAutos.getSelectedRow(), 0)));

                control.borrarAuto(idAuto);

                mostrarMensaje("Auto eliminado con éxito", "Info", "Borrado Exitoso");
                cargarTabla();
            } else {
                mostrarMensaje("No selecciono un registro para eliminar", "Error al eliminar", "Error");
            }

        } else {
            mostrarMensaje("La tabla esta vacia, no se puede eliminar", "Error", "Error al eliminar");
        }
    }

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {
        //Control de que la tabla no este vacio
        if (tablaAutos.getRowCount() > 0) {
            //valido que se haya seleccionado un registro
            if (tablaAutos.getSelectedRow() != -1) {
                //obtener la id del auto que quiero modificar
                int idAuto = Integer.parseInt(String.valueOf(tablaAutos.getValueAt(tablaAutos.getSelectedRow(), 0)));

                ModificarAuto modif = new ModificarAuto(idAuto);
                modif.setVisible(true);
                modif.setLocationRelativeTo(null);

                //al apretar modificar, la ventana actual se cierra
                this.dispose();


            } else {
                mostrarMensaje("No selecciono un registro para modificar", "Error al modificar", "Error");
            }

        } else {
            mostrarMensaje("La tabla esta vacia, no se puede modificar", "Error", "Error al modificar");
        }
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