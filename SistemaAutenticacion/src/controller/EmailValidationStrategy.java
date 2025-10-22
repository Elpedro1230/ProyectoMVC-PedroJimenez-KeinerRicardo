package controller;

public class EmailValidationStrategy implements ValidationStrategy {

    @Override
    public boolean validate(String email) {
        boolean isValid = email != null && email.contains("@") && email.contains(".");
        System.out.println("Validando email: " + (isValid ? "Válido" : "Inválido"));
        return isValid;
    }
}
