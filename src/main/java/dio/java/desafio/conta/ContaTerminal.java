package dio.java.desafio.conta;

import dio.java.desafio.validation.ValidationAccountNumber;
import dio.java.desafio.validation.ValidationAgencyNumber;
import dio.java.desafio.validation.ValidationClientCPF;
import dio.java.desafio.validation.ValidationClientName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContaTerminal {

    private String clientFirstName;
    private String clientLastName;
    private String clientCpf;
    private String accountNumber;
    private String agencyNumber;
    // private double avaliableBalance;

    private ValidationClientName validationClientName = new ValidationClientName();
    private ValidationClientCPF validationClientCpf = new ValidationClientCPF();
    private ValidationAgencyNumber validationAgencyNumber = new ValidationAgencyNumber();
    private ValidationAccountNumber validationAccountNumber = new ValidationAccountNumber();

    public void startAplication() {
        messageInitial();
    }

    public void messageInitial() {
        System.out.println("\nOlá! Seja bem vindo ao Bank of Bank!");

        messageClientNameInput();

        messageClientCpfInput( getClientFirstName() );

        allDataAccountGenerated();

        customerAccountOpeningDataMessage( getClientFirstName() );
    }

    public void messageClientNameInput() {
        clientFirstName = validationClientName.firstName( getClientFirstName() );

        clientLastName = validationClientName.lastName( getClientLastName() );
    }

    public void messageClientCpfInput(String clientFirstName) {
        System.out.printf("\nLegal, %s! Agora, digite seu número de CPF: ", clientFirstName);

        clientCpf = validationClientCpf.validation( getClientCpf() );
    }

    public void generatedAgencyAndAccountNumbers() {
        setAccountNumber( validationAccountNumber.validation("número da conta", getAccountNumber()) );

        setAgencyNumber(validationAgencyNumber.validation("agência", getAgencyNumber()));
    }

    public void allDataAccountGenerated() {
        generatedAgencyAndAccountNumbers();
    }

    public void customerAccountOpeningDataMessage(String clientFirstName) {
        System.out.printf("\n%s, obrigado por fazer parte do Bank of Bank!", clientFirstName);

        System.out.println("\nEstamos gerando os dados da sua nova conta conosco...");

        System.out.printf("\nSua agência é: %s", getAgencyNumber());

        System.out.printf("\nSua conta é: %s", getAccountNumber());

        System.out.println("\nUtilize esses dados para fazer login em nosso sistema e aproveitar tudo o que o Bank of Bank disponibiliza para você!");

        System.out.printf("\nFicamos muito felizes por te ter aqui, %s! :)", clientFirstName);
    }

}
