package dio.java.desafio.validation;

import dio.java.desafio.regex.RegexOnlyNumbers;
import dio.java.desafio.util.FormatterCPF;

import java.util.Scanner;

public class ValidationClientCPF {

    private final Scanner scanner = new Scanner(System.in);
    private final RegexOnlyNumbers regexOnlyNumbers = new RegexOnlyNumbers();
    private final FormatterCPF formatterCPF = new FormatterCPF();

    public String validation(String cpf) {

        cpf = scanner.nextLine();

        regexOnlyNumbers.validateOnlyNumbers("cpf", cpf);

        if (cpf.trim().length() != 11) {
            throw new RuntimeException("O campo CPF precisa ter 11 números! Por favor, tente novamente.");
        }

        return formatterCPF.cpfFormated(cpf);
    }

}
