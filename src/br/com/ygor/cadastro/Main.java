package br.com.ygor.cadastro;

import br.com.ygor.cadastro.model.Person;
import br.com.ygor.cadastro.view.PersonForm;

public class Main {
    static void main(){
        Person person = PersonForm.registerPerson();
        System.out.println(person);
    }
}
