package br.com.ygor.cadastro.view;

import br.com.ygor.cadastro.model.Person;
import br.com.ygor.cadastro.util.UserEntry;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class PersonForm {

    private static ArrayList<String> getQuestions() {
        ArrayList<String> questions = new ArrayList<>();
        File form = new File("forms/form.txt");
        try (FileReader fr = new FileReader(form)) {
            String line;
            BufferedReader br = new BufferedReader(fr);
            while ((line = br.readLine()) != null) {
                questions.add(line);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao obter perguntas do formulário.");
        }
        return questions;
    }

    public static Person createPerson() {
        ArrayList<String> questions = getQuestions();
        String name = UserEntry.readEntry(questions.get(0));
        String email = UserEntry.readEntry(questions.get(1));
        LocalDate birthDate = LocalDate.parse(UserEntry.readEntry(questions.get(2)), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String heightStr = UserEntry.readEntry(questions.get(3)).replace(',', '.');
        double height = Double.parseDouble(heightStr);
        return new Person(name, email, birthDate, height);
    }
}
