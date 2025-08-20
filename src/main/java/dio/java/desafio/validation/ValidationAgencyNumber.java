package dio.java.desafio.validation;

import dio.java.desafio.randomNumbers.GeneratedNumbers;
import dio.java.desafio.regex.RegexOnlyNumbers;
import dio.java.desafio.util.FormatterAgencyNumber;

public class ValidationAgencyNumber {

    RegexOnlyNumbers regex = new RegexOnlyNumbers();
    GeneratedNumbers generatedNumbers = new GeneratedNumbers();
    FormatterAgencyNumber formatterAgencyNumber = new FormatterAgencyNumber();

    public String validation(String fieldName, String agencyNumber) {
        agencyNumber = String.valueOf(generatedNumbers.generated(10000, 90000));

        regex.validateOnlyNumbers(fieldName, agencyNumber);

        if (agencyNumber.trim().length() != 5) {
            throw new RuntimeException("Houve um erro ao gerar sua conta. Ela precisa ter 5 números e foi gerada com: " + agencyNumber.trim().length() + " Já estamos trabalhando para solucionar isto o mais rápido possível!");
        }

        return formatterAgencyNumber.agencyFormated(agencyNumber);
    }

}
