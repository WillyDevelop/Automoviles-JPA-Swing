package com.willydev.logica;

import com.willydev.persistencia.ControladoraPersistencia;

import java.util.List;

public class Controladora {

    // Instancia que conecta la lógica con la capa de persistencia
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    //Metodo para procesar y dar de alta a un nuevo vehiculo
    public void AgregarAutomovil(String modelo, String marca, String motor,String color, String patente, int cantPuertas) {
        //creamos el objeto Automovil y mapeamos los datos recibido de la GUI
        Automovil auto = new Automovil();
        auto.setModelo(modelo);
        auto.setMarca(marca);
        auto.setMotor(motor);
        auto.setColor(color);
        auto.setPatente(patente);
        auto.setCantPuertas(cantPuertas);

        //Enviamos el objeto completo a la persistencia para ser guardado
        controlPersis.crearAutomovil(auto);
    }

    //metodo puente para obtener la lista completa de vehiculos
    public List<Automovil> traerAutomoviles() {
        return controlPersis.traerAutomoviles();
    }

    //metodo puente para solicitar el borrado de un registro por su ID
    public void borrarAuto(int id) {
        controlPersis.borrarAuto(id);
    }

    //metodo puente pra buscar un auto especifico antes de editarlo
    public Automovil traerAuto(int idAuto) {
        return controlPersis.traerAuto(idAuto);
    }

    //metodo para actualizar los datos de un automovil existente
    public void modificarAuto(Automovil auto, String marca, String motor,String modelo, String color, String patente, int cantPuertas) {

        //Actualizamos los atributos del objeto que ya traiamos de la base de datos
        auto.setModelo(modelo);
        auto.setMotor(motor);
        auto.setColor(color);
        auto.setPatente(patente);
        auto.setCantPuertas(cantPuertas);
        auto.setMarca(marca);

        //le pido a la persis que modifique
        controlPersis.modificarAuto(auto);
    }
}
