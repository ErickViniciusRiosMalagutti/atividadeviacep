package br.unipar.devbackend.agendaenderecos.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerUtil {
    private static EntityManagerFactory emf; //fabrica de gerenciadores de entidade
    private static EntityManager em; //gerenciador de entidade

    private EntityManagerUtil() {} //construtor vazio, evitar instanciacao

    public static EntityManagerFactory getEmf() {
        if (emf == null) {
            emf = Persistence.createEntityManagerFactory("agendaEnderecosPU");
            System.out.println("conexao com banco de dados estabelecida");
        }
        return emf;
    }

    public static void closeEmf(){
        if(emf == null && emf.isOpen()){
            emf.close();
            System.out.println("conexao com banco de dados encerrada");
        }
    }
    public static EntityManager getEm() { //retorn o gerenciador de requisicoes do bando de dados
        if(em == null || !em.isOpen()){
            em = emf.createEntityManager();
            System.out.println("entityManager criador ");
        }
        return em;
    }
}
