package br.com.ygor.cadastro.util;

import java.io.IOException;
import java.util.Scanner;

public class UserEntry {
    private static final Scanner scanner = new Scanner(System.in);

    public static String readEntry(String question) {
        System.out.println(question);
        return scanner.nextLine();
    }

    public static String readEntry() {
        return scanner.nextLine();
    }
}
