package dio.java.desafio.validation;

import dio.java.desafio.randomNumbers.GeneratedNumbers;
import dio.java.desafio.regex.RegexOnlyNumbers;
import dio.java.desafio.util.FormatterAccountNumber;

public class ValidationAccountNumber {

    RegexOnlyNumbers regexOnlyNumbers = new RegexOnlyNumbers();
    GeneratedNumbers generatedNumbers = new GeneratedNumbers();
    FormatterAccountNumber formatterAccountNumber = new FormatterAccountNumber();

    public String validation(String fieldName, String accountNumber) {
        // String strAccountNumber = String.valueOf(accountNumber);
        accountNumber = String.valueOf(generatedNumbers.generated(1000000, 9000000));

        regexOnlyNumbers.validateOnlyNumbers(fieldName, accountNumber);

        if (accountNumber.trim().length() != 7) {
            throw new RuntimeException("Houve um erro ao gerar sua conta, ela precisa ter 5 números e retornou: " + accountNumber.length() + " números. Já estamos trabalhando para solucionar isto!");
        }

        return formatterAccountNumber.accountFormated(accountNumber);
    }

}
