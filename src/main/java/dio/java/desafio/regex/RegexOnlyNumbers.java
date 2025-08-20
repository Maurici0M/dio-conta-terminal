package dio.java.desafio.regex;

import java.util.Objects;

public class RegexOnlyNumbers {
    private final String regex = "^\\d+$";

    public String validateOnlyNumbers(String fieldName, String number) {
        if (Objects.isNull(fieldName) || fieldName.trim().isEmpty()) {
            throw new RuntimeException(
                    "O nome do campo que será validado está vazio! Por favor, adicione um valor válido para o funcionamento da validação!"
            );
        }

        else if (Objects.isNull(number) || number.trim().isEmpty()) {
            throw new RuntimeException("Houve um erro ao validar o campo: " + fieldName.toUpperCase() + " que retornou vazio. Já estamos trabalhando para solucionarmos o problema! Por favor, tente novamente mais tarde.");
        }

        else if (!number.trim().matches(regex)) {
            throw new RuntimeException("Houve um erro de validação, e o valor gerado não está dentro do padrão numérico que esperamos. Já estamos verificando o que pode ter causado isso!");
        }

        return number;
    }

}
