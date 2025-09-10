package br.unipar.devbackend.agendaenderecos.dao;
import br.unipar.devbackend.agendaenderecos.model.Endereco;
import jakarta.persistence.EntityManager;

import java.util.List;

public class EnderecoDAO {
    EntityManager em;

    public EnderecoDAO(EntityManager em) {
        this.em = em;

    }
    public Endereco gravar (Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.persist(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco gravado com sucesso!");
            return endereco;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro, algo deu errado"+ ex.getMessage());
            return null;
        }finally{
            em.close();
            System.out.println("EntityManager fechado");
        }
    }

    public Endereco editar (Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.merge(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco editado com sucesso!");
            return endereco;
        }catch(Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro, algo deu errado" + ex.getMessage());
            return null;
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManager fechado");
            }

        }
    }
public Endereco findbyid (Long id) {
        return em.find(Endereco.class, id);
}

public List<Endereco> findbyCep (String cep) {
        return em.createQuery("SELECT t FROM Endereco t WHERE t.cep = :p_cep",
                Endereco.class).setParameter("p_cep", cep).getResultList();

}
public List<Endereco> findbyAll () {
        return em.createQuery("SELECT t FROM Endereco t ", Endereco.class).getResultList();
}

public Boolean delete (Endereco endereco) {
        try{
            em.getTransaction().begin();
            em.remove(endereco);
            em.getTransaction().commit();
            System.out.println("Endereco removido com sucesso!");
            return true;

        }catch (Exception ex){
            em.getTransaction().rollback();
            System.out.println("Erro, algo deu errado"+ ex.getMessage());
            return false;
        }finally{
            if(em.isOpen()){
                em.close();
                System.out.println("EntityManager fechado");
            }
        }
}
}
