package br.com.ygor.cadastro.view;

import br.com.ygor.cadastro.model.Person;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonForm {
    private static ArrayList<String> getQuestions() {
        ArrayList<String> questions = new ArrayList<>();
        File form = new File("forms/form.txt");
        try(FileReader fr = new FileReader(form)){
            String line;
            BufferedReader br = new BufferedReader(fr);
            while ((line = br.readLine()) != null){
                questions.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao obter perguntas do formulário.");
        }
        return questions;
    }

    public static Person registerPerson(){
        double height = 0;
        String name = "", email = "";
        LocalDate birthDate = LocalDate.now();
        ArrayList<String> questions = getQuestions();
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < questions.size(); i++) {
            System.out.println(questions.get(i));
            switch (i){
                case 0:
                    name = scanner.nextLine(); break;
                case 1:
                    email = scanner.nextLine(); break;
                case 2:
                    String birthDateString = scanner.nextLine();
                    birthDate = LocalDate.parse(birthDateString,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    break;
                case 3:
                    height = scanner.nextDouble(); break;
                default:
                    System.out.println("Pergunta não mapeada");
            }
        }
        scanner.close();
        return new Person(name, email, birthDate, height);
    }
}
