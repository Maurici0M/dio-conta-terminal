package dio.java.desafio.accountDataGenerated;

import dio.java.desafio.randomNumbers.GeneratedNumbers;
import dio.java.desafio.util.FormatterAgencyNumber;

public class AgencyNumberGenerated {
    private final GeneratedNumbers generatedNumbers = new GeneratedNumbers();
    private final FormatterAgencyNumber formatterAgencyNumber = new FormatterAgencyNumber();
    private int agencyNumber;

    public String generated() {
        agencyNumber = generatedNumbers.generated(10000, 90000);

        return  formatterAgencyNumber.agencyFormated( String.valueOf(agencyNumber) );
    }

}
