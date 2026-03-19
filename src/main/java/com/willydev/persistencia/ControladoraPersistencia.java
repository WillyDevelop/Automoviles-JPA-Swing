package com.willydev.persistencia;

import com.willydev.logica.Automovil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

//Clase encargada de la persistencia de datos para la entidad Automovil
//Implementa el patrón DAO (Data Access Object) utilizando JPA y Hibernate
public class ControladoraPersistencia {

    //Fabrica de gestores de entidades vinculada a la unidad de persistencia del proyecto
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("AutomovilesPU");

    //Registra un nuevo automovil en la base de datos
    public void crearAutomovil(Automovil auto) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(auto);
            em.getTransaction().commit();
        }catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e; // Relanzamos para que la lógica sepa que falló
        } finally {
            em.close();
        }
    }

    //Recupera la lista completa de automoviles desde la base de datos
    public List<Automovil> traerAutomoviles() {
        EntityManager em = emf.createEntityManager();
        List<Automovil> lista = em.createQuery("SELECT a FROM Automovil a", Automovil.class).getResultList();
        em.close();
        return lista;
    }

    //elimina un registro de la base de datos mediante su id
    public void borrarAuto(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            // Iniciamos la transacción
            em.getTransaction().begin();

            // Buscamos el auto por su ID
            Automovil auto = em.find(Automovil.class, id);

            // Si el auto existe, lo borramos
            if (auto != null) {
                em.remove(auto);
            }

            // Confirmamos los cambios
            em.getTransaction().commit();
        } catch (Exception e) {
            // Si algo sale mal, volvemos atrás
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.out.println("Error al borrar: " + e.getMessage());
        } finally {
            // Cerramos la conexión para no gastar memoria
            em.close();
        }
    }

    //Busca un automóvil específico por su ID.
    public Automovil traerAuto(int idAuto) {
        //Creamos el EntityManager. emf ya esta definida arriba en la clase
        EntityManager em = emf.createEntityManager();
        try {
            // Usamos em.find() para buscar la entidad por su ID.
            return em.find(Automovil.class, idAuto);
        } finally {
            //Siempre cerramos el EntityManager para no gastar memoria
            em.close();
        }
    }

    //Actualiza la información de un automóvil existente
    public void modificarAuto(Automovil auto) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            //merge sincroniza el objeto auto con el registro de la BD
            em.merge(auto);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()){
                em.getTransaction().rollback();
            }
            System.out.println("Error al modificar: " + e.getMessage());
        } finally {
            em.close();
        }
    }
}
