package dio.java.desafio.accountDataGenerated;

import dio.java.desafio.randomNumbers.GeneratedNumbers;
import dio.java.desafio.util.FormatterAccountNumber;

public class AccountNumberGenerated {

    private final GeneratedNumbers generatedNumbers = new GeneratedNumbers();
    private final FormatterAccountNumber formatterAccountNumber = new FormatterAccountNumber();
    private int accountNumber;

    public String generated() {
        accountNumber = generatedNumbers.generated(1000000, 90000000);

        return formatterAccountNumber.accountFormated( String.valueOf(accountNumber) );
    }

}
