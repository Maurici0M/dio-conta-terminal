package dio.java.desafio.util;

import dio.java.desafio.regex.RegexOnlyNumbers;

public class FormatterAgencyNumber {

    private final RegexOnlyNumbers regex = new RegexOnlyNumbers();

    // a agência tem 5 números
    public String agencyFormated(String agencyNumber) {
        String strAgencyNumber = String.valueOf(agencyNumber);

        regex.validateOnlyNumbers("agência", strAgencyNumber);

        return strAgencyNumber.substring(0, 4) + "-" +
                strAgencyNumber.substring(4);
    }

}
