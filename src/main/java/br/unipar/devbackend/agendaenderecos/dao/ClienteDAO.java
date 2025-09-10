package br.unipar.devbackend.agendaenderecos.dao;
import br.unipar.devbackend.agendaenderecos.model.Clientes;
import jakarta.persistence.EntityManager;

import java.util.List;

public class ClienteDAO {

    EntityManager em;

    public ClienteDAO (EntityManager em) {
        this.em = em;
    }

    public Clientes gravar(Clientes cliente) {
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
            System.out.println("Cliente gravado com sucesso!");
            return cliente;
        } catch (Exception ex) {
            em.getTransaction().rollback();
            System.out.println("Algo de errado não deu certo ao salvar: " + ex.getMessage());
            return null;
        } finally {
            if(em.isOpen()) {
                em.close();
                System.out.println("EntityManager fechado.");
            }
        }
    }

    public Clientes editar(Clientes cliente) {
        try {
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
            System.out.println("Cliente editado com sucesso!");
            return cliente;
        } catch (Exception ex) {
            em.getTransaction().rollback();
            System.out.println("Algo de errado não deu certo ao editar: " + ex.getMessage());
            return null;
        } finally {
            if (em.isOpen()) {
                em.close();
                System.out.println("EntityManager fechado.");
            }
        }
    }

    public Clientes findById(Long id) {
        return em.find(Clientes.class, id);
    }

    public List<Clientes> findByEmail(String email) {
        return em.createQuery("SELECT t FROM Clientes t WHERE t.email = :p_email",
                        Clientes.class)
                .setParameter("p_email", email).getResultList();
    }

    public List<Clientes> findAll() {
        return em.createQuery("SELECT t FROM Clientes t", Clientes.class)
                .getResultList();
    }

    public Boolean delete(Clientes cliente) {
        try {
            em.getTransaction().begin();
            em.remove(cliente);
            em.getTransaction().commit();
            System.out.println("Cliente removido com sucesso!");
            return true;
        } catch (Exception ex) {
            em.getTransaction().rollback();
            System.out.println("Algo de errado não deu certo ao remover: "
                    + ex.getMessage());
            return false;
        } finally {
            if(em.isOpen()) {
                em.close();
                System.out.println("EntityManager fechado.");
            }
        }
    }
}
