package dio.java.desafio.util;

import dio.java.desafio.regex.RegexOnlyNumbers;

public class FormatterAccountNumber {

    private final RegexOnlyNumbers regex = new RegexOnlyNumbers();

    // a conta tem 7 números
    public String accountFormated(String accountNumber) {
        String strAccountNumber = String.valueOf(accountNumber);

        regex.validateOnlyNumbers("conta", strAccountNumber);

        return strAccountNumber.substring(0, 3) + "." +
                strAccountNumber.substring(3, 6) + "-" +
                strAccountNumber.substring(6);
    }
}
