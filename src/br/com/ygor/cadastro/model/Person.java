package br.com.ygor.cadastro.model;

import java.time.LocalDate;

public class Person {
    private int id;
    private String name;
    private String email;
    private LocalDate birthDate;
    private double height;

    public Person(int id, String name, String email, LocalDate birthDate, double height) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.height = height;
    }

    public Person(String name, String email, LocalDate birthDate, double height) {
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.height = height;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return name + "\n" + email + "\n" + birthDate + "\n" + height;
    }
}
