package br.com.ygor.cadastro.repository;

import br.com.ygor.cadastro.model.Person;

import java.io.*;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PersonRepository {
    private int countRegisters(){
        int registers = 0;
        Path dir = Path.of("users/");
        try(DirectoryStream<Path> stream = Files.newDirectoryStream(dir)){
            for (Path path : stream) {
                registers++;
            }
        }catch (IOException e){
            throw new RuntimeException("Erro ao contar arquivos");
        }
        return registers;
    }

    public void textSave(Person person){
        int resgiter = countRegisters() + 1;
        String content = String.format("%d\n%s\n%s\n%s\n%.2f",
                resgiter,
                person.getName().toUpperCase(),
                person.getEmail().toUpperCase(),
                person.getBirthDate().toString(),
                person.getHeight());
        String title = String.format("%d-%s.txt",resgiter,person.getName().toUpperCase());
        File file = new File("users/",title);
        try(FileWriter fw = new FileWriter(file)){
            fw.write(content);
            fw.flush();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao criar arquivo com o usuário");
        }
    }

    public void serializableSave(Person person){
        int resgiter = countRegisters() + 1;
        person.setId(resgiter);
        String title = String.format("%d-%s.txt",resgiter,person.getName().toUpperCase());
        Path file = Path.of("users/",title);
        try(ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file))){
            oos.writeObject(person);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao criar arquivo com o usuário");
        }
    }

    public Person serializableRecover(Path path){
        Person person;
        try(ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))){
            person = (Person) ois.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao recuperar informações do usuário");
        }
        return person;
    }

    public List<Person> getPeople(){
        List<Person> people = new ArrayList<>();
        Path dir = Path.of("users/");
        try(DirectoryStream<Path> stream = Files.newDirectoryStream(dir)){
            for (Path path : stream) {
               people.add(serializableRecover(path));
            }
        }catch (IOException e){
            throw new RuntimeException("Erro ao recuperar todos os registros");
        }
        return people;
    }

    public void listRegistredUsers(){
        List<Person> people = getPeople();
        people.sort(Comparator.comparing(Person::getId));
        System.out.println("======================================");
        System.out.println("==========Usuários Cadastrados========");
        System.out.println("======================================");
        for (Person person : people){
            System.out.printf("%d - %s%n",person.getId(),person.getName());
        }
    }
}
