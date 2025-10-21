package model;

public class AttemptLimitDecorator  extends AuthenticatorDecorator {
    private int maxAttempts;
    private int currentAttempts;

    public AttemptLimitDecorator(Authenticator authenticator, int maxAttempts) {
        super(authenticator);
        this.maxAttempts = maxAttempts;
        this.currentAttempts = 0;
    }

    @Override
    public boolean authenticate(String username, String credential) {
        if (currentAttempts >= maxAttempts) {
            System.out.println("Cuenta bloqueada. Demasiados intentos fallidos.");
            return false;
        }

        boolean result = super.authenticate(username, credential);

        if (!result) {
            currentAttempts++;
            System.out.println("Intento fallido " + currentAttempts + "/" + maxAttempts);
        } else {
            currentAttempts = 0; // Resetear intentos si es exitoso
        }

        return result;
    }

    @Override
    public String getMethodName() {
        return super.getMethodName() + " (con límite de intentos)";
    }
}
