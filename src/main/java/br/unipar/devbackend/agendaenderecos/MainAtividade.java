package br.unipar.devbackend.agendaenderecos;

import br.unipar.devbackend.agendaenderecos.dao.ClienteDAO;
import br.unipar.devbackend.agendaenderecos.dao.EnderecoDAO;
import br.unipar.devbackend.agendaenderecos.model.Clientes;
import br.unipar.devbackend.agendaenderecos.model.Endereco;
import br.unipar.devbackend.agendaenderecos.service.ViaCepService;
import br.unipar.devbackend.agendaenderecos.utils.EntityManagerUtil;
import jakarta.xml.bind.JAXBException;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class MainAtividade {
    public static void main(String[] args) throws JAXBException, IOException {
        Scanner scan = new Scanner(System.in);

        System.out.println("informar o cep");
        String cep = scan.nextLine();

        System.out.println("cep informado " + cep);


        EntityManagerUtil.getEmf();
        EnderecoDAO endDAO = new EnderecoDAO(EntityManagerUtil.getEm());
        List<Endereco> enderecosList = endDAO.findbyCep(cep);

        if(enderecosList.isEmpty()){
            System.out.println("nao tem endereco com esse cep");
            ViaCepService viaCepService = new ViaCepService();



            Endereco endereco = viaCepService.buscarCep(cep);
            endereco.setDataCadastro(LocalDateTime.now());

            EnderecoDAO enderecoViaCepDAO = new EnderecoDAO(EntityManagerUtil.getEm());
            enderecoViaCepDAO.gravar(endereco);

        }else{ //se existir

            System.out.println("tem endereco com esse cep");

            System.out.println("por favor, cadastre um novo cliente");

            Clientes novoCliente = new Clientes();
            System.out.println("informe o nome do cliente");
            novoCliente.setNome(scan.nextLine());
            System.out.println("informe o email do cliente");
            novoCliente.setEmail(scan.nextLine());
            System.out.println("informe a data de nascimento do cliente");
            novoCliente.setDataDeNascimento(new Date(scan.nextLine()));


            ClienteDAO cliDAO = new ClienteDAO(EntityManagerUtil.getEm());
            cliDAO.gravar(novoCliente);


            for(Endereco endereco : enderecosList){
                endereco.setCliente(novoCliente);
                System.out.println(endereco.toString());

                EnderecoDAO newEnderDAO = new EnderecoDAO(EntityManagerUtil.getEm());
                newEnderDAO.editar(endereco);
            }




        }


        EntityManagerUtil.closeEmf();


    }
}
