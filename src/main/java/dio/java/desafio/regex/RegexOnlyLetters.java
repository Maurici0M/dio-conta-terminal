package dio.java.desafio.regex;

import java.util.Objects;

public class RegexOnlyLetters {
    private final String errorMessageDefault = "Houve um erro na validação! ";

    public String validationOnlyLetterWithoutSpaces(String fieldName, String text) {

        String onlyLettersWithoutSpaces = "^[\\p{L}]+$";

        if (Objects.isNull(text) || text.trim().isEmpty()) {
            throw new RuntimeException(errorMessageDefault + "O campo " + fieldName.toUpperCase() + "não pode estar vazio!");
        } else if (text.trim().matches(onlyLettersWithoutSpaces)) {
            return text;
        } else {
            throw new RuntimeException(
                    errorMessageDefault + "\nDigite somente o seu primeiro nome, sem espaços, números ou caracteres especiais!"
            );
        }
    }

    public String validationOnlyLetterWithSpaces(String fieldName, String text) {

        String onlyLettersWithSpaces = "^[\\p{L}\\s]+$";

        if (Objects.isNull(text) || text.trim().isEmpty()) {
            throw new RuntimeException(errorMessageDefault + "O campo " + fieldName.toUpperCase() + "não pode estar vazio!");
        } else if (text.trim().matches(onlyLettersWithSpaces)) {
            return text.toUpperCase();
        } else {
            throw new RuntimeException(
                    errorMessageDefault + "\nDigite somente o seu primeiro nome, sem espaços, números ou caracteres especiais!"
            );
        }
    }

}
