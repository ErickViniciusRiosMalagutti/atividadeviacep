package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Clientes;
import br.unipar.devbackend.agendaenderecos.model.Endereco;
import br.unipar.devbackend.agendaenderecos.utils.EntityManagerUtil;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerUtil.getEmf();
        Endereco endereco = new Endereco();
        endereco.setCep("12345-123");
        endereco.setLogradouro("Rua mamaco");
        endereco.setBairro("bananal");
        endereco.setComplemento("Casa amrela");
        endereco.setLocalidade("BANANIL");
        endereco.setUf("SP");


        EnderecoDAO dao = new EnderecoDAO(EntityManagerUtil.getEm());
       List<Endereco> enderecos = dao.findbyCep("00000-000");

       for (Endereco end : enderecos) {
           System.out.println("cep " + end.getCep()+
                   "logradouro " + end.getLogradouro()+
                   "bairro " + end.getBairro()+
                   "localiade " + end.getLocalidade() + " / " + end.getUf());
       }


        EntityManagerUtil.closeEmf();
    }

//        EntityManager em = EntityManagerUtil.getEm();
//        Clientes cliente = em.find(Clientes.class, 1);
//
//        System.out.println("email anterior do: " + cliente.getNome() + ": " + cliente.getEmail());
//
//        cliente.setEmail("sla@gmail.com");
//
//            try{
//            em.getTransaction().begin();
//            em.merge(cliente);
//            em.getTransaction().commit();
//            }catch(Exception e){
//                em.getTransaction().rollback();
//                System.out.println("algo de errado" + e.getMessage());;
//            }finally{
//                System.out.println("email novo do: " + cliente.getNome() + ": " + cliente.getEmail());
//            }
//    }


//
//        EntityManager em = EntityManagerUtil.getEm();
//        List<Clientes> clientes = new ArrayList<>();
//        em.createQuery("SELECT t from Clientes t", Clientes.class).getResultList();
//
//        for(Clientes cli : clientes){
//            System.out.println(cli.getId() + " " + cli.getNome());
//        }
//    }



//    public static void main(String[] args) {
//        EntityManagerUtil.getEmf();
//
//        EntityManager em = EntityManagerUtil.getEm();
//        Clientes cliente = em.find(Clientes.class, 1);
//
//        System.out.println("cliente " + cliente.getNome() + "email " + cliente.getEmail() +"data de nascimento " + cliente.getDataDeNascimento());
//        System.out.println("endereco do cliente " + cliente.getNome());
//        for(Endereco end : cliente.getEnderecos()) {
//            System.out.println("cep " + end.getCep()+
//            "logradouro " + end.getLogradouro()+
//             "bairro " + end.getBairro()+
//              "localiade " + end.getLocalidade() + " / " + end.getUf()      );
//        }

//        EntityManagerUtil.getEmf();
//
//        Clientes cliente = new Clientes();
//        cliente.setNome("joao ze");
//        cliente.setEmail("joaozeze@gmail.com");
//        cliente.setDataDeNascimento(new Date("1990/01/01"));
//
//        Endereco endereco = new Endereco();
//        endereco.setCep("00000-000");
//        endereco.setLogradouro("Rio Grande");
//        endereco.setBairro("rua");
//        endereco.setLocalidade("cascavel");
//        endereco.setUf("PR");
//        endereco.setCliente(cliente);
//
//        cliente.getEnderecos().add(endereco);
//
//        EntityManager em = EntityManagerUtil.getEm();
//        try{
//            em.getTransaction().begin();
//            em.persist(cliente);
//            em.getTransaction().commit();
//        }catch (Exception ex){
//            em.getTransaction().rollback();
//            System.err.println("erro ao persistir ao cliente" + ex.getMessage());
//        }finally{
//            if (em.isOpen()){
//                em.close();
//                System.out.println("Entity manager fechado");
//            }
//            EntityManagerUtil.closeEmf();
//        }
//
    }
    
    
    
    
//    public static void main(String[] args){
//        EntityManagerUtil.getEmf();
//        System.out.println("Hello World");
//
//        Endereco endereco = new Endereco();
//        endereco.setCep("00000-000");
//        endereco.setLogradouro("Rio Grande");
//        endereco.setComplemento("apto 101");
//        endereco.setBairro("centro");
//        endereco.setLocalidade("cascavel");
//        endereco.setUf("pr");
//
//        EntityManager em = EntityManagerUtil.getEm();
//        try{
//            em.getTransaction().begin();
//            em.persist(endereco);
//            em.getTransaction().commit();
//        }catch(Exception ex){
//            em.getTransaction().rollback();
//            System.out.println("erro ao persistir o endereco " + ex.getMessage());
//        }finally{
//            if (em.isOpen()){
//                em.close();
//                System.out.println("Entity manager fechado");
//            }
//            EntityManagerUtil.closeEmf();
//        }
//
//    }
//

