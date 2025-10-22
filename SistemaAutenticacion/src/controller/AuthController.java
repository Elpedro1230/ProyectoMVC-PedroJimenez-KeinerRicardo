package controller;
import model.*;

public class AuthController {
    private Authenticator authenticator;
    private ValidationStrategy validationStrategy;

    public AuthController() {
        // Por defecto usamos autenticación normal sin decoradores
        this.authenticator = AuthenticatorFactory.createAuthenticator("password");
        this.validationStrategy = new PasswordStrengthStrategy();
    }

    public void setAuthenticationMethod(String method) {
        this.authenticator = AuthenticatorFactory.createAuthenticator(method);

        // Cambiar estrategia de validación según el metodo
        if ("google".equals(method) || "facebook".equals(method)) {
            this.validationStrategy = new EmailValidationStrategy();
        } else {
            this.validationStrategy = new PasswordStrengthStrategy();
        }
    }

    public void addAttemptLimit(int maxAttempts) {
        this.authenticator = new AttemptLimitDecorator(authenticator, maxAttempts);
    }

    public void addTwoFactorAuth() {
        this.authenticator = new TwoFactorDecorator(authenticator);
    }

    public boolean login(String username, String credential) {
        System.out.println("\n=== INICIANDO LOGIN ===");
        System.out.println("Método: " + authenticator.getMethodName());

        // Primero validamos las credenciales
        if (!validationStrategy.validate(username)) {
            return false;
        }

        // Luego intentamos autenticar
        return authenticator.authenticate(username, credential);
    }

    public String getCurrentMethod() {
        return authenticator.getMethodName();
    }
}
