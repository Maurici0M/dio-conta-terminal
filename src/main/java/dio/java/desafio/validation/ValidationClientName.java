package dio.java.desafio.validation;

import dio.java.desafio.regex.RegexOnlyLetters;

import java.util.Scanner;

public class ValidationClientName {
    private final String messageErrorDefault = "Houve um erro ao validar os dados! ";
    private final RegexOnlyLetters regexOnlyLetters = new RegexOnlyLetters();
    private final Scanner scanner = new Scanner(System.in);

    public String firstName(String clientFirstName) {
        System.out.println("\nPara iniciarmos a abertura de sua conta, digite o seu nome:\n");

        clientFirstName = scanner.nextLine();

        regexOnlyLetters.validationOnlyLetterWithoutSpaces("nome", clientFirstName);

        if (clientFirstName.trim().length() > 3) {
            return clientFirstName.toUpperCase();
        } else {
            throw new RuntimeException(messageErrorDefault + " Isso já foi reportado estamos análisando o que ocorreu, por favor, tente novamente mais tarde.");
        }
    }

    public String lastName(String clientLastName) {
        System.out.println("\nAgora, digite o seu sobrenome:\n");

        clientLastName = scanner.nextLine();

        regexOnlyLetters.validationOnlyLetterWithSpaces("sobrenome", clientLastName);

        if (clientLastName.trim().length() > 3) {
            return clientLastName.toUpperCase();
        } else {
            throw new RuntimeException(messageErrorDefault + "Isso já foi reportado estamos análisando o que ocorreu, por favor, tente novamente mais tarde.");
        }
    }

}
