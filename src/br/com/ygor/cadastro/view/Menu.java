package br.com.ygor.cadastro.view;

import br.com.ygor.cadastro.model.Person;
import br.com.ygor.cadastro.repository.PersonRepository;
import br.com.ygor.cadastro.util.UserEntry;

public class Menu {
    private void principalMessage(){
        System.out.println("==========Sistema de Cadastro==========");
        System.out.println("1 - Cadastrar usuário\n" +
                "2 - Listar todos os usuários cadastrados\n" +
                "3 - Cadastrar nova pergunta no formulário\n" +
                "4 - Deletar pergunta do formulário\n" +
                "5 - Pesquisar usuário por nome, idade ou e-mail");

    }

    public void start(){
        PersonRepository repository = new PersonRepository();
        principalMessage();
        String entry = UserEntry.readEntry();

        switch (Integer.parseInt(entry)){
            case 1:
                Person person = PersonForm.createPerson();
                repository.serializableSave(person);
                break;
            case 2:
                repository.listRegistredUsers(); break;
            case 3:
                System.out.println("Cadastrar pergunta"); break;
            case 4:
                System.out.println("Deletar pergunta"); break;
            case 5:
                System.out.println("Pesquisar"); break;
            default:
                System.out.println("Opção inválida");
        }
    }
}
