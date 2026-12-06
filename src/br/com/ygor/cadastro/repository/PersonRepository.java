package br.com.ygor.cadastro.repository;

import br.com.ygor.cadastro.model.Person;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonRepository {
    public void save(Person person){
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
}
