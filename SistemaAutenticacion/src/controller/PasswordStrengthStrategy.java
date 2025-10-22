package controller;

public class PasswordStrengthStrategy implements ValidationStrategy {

    @Override
    public boolean validate(String password) {
        if (password == null || password.length() < 6) {
            System.out.println("Contraseña muy débil (mínimo 6 caracteres)");
            return false;
        }

        System.out.println("Contraseña válida");
        return true;
    }
}
