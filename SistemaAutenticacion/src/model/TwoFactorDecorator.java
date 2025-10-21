package model;

public class TwoFactorDecorator extends AuthenticatorDecorator{

    public TwoFactorDecorator(Authenticator authenticator) {
        super(authenticator);
    }

    @Override
    public boolean authenticate(String username, String credential) {
        // Primero hacemos la autenticación normal
        boolean firstStep = super.authenticate(username, credential);

        if (!firstStep) {
            return false;
        }

        // Si la primera autenticación fue exitosa, hacemos la segunda
        System.out.println("Enviando código de verificación al teléfono...");
        System.out.println("Código 123456 verificado correctamente");
        return true;
    }

    @Override
    public String getMethodName() {
        return super.getMethodName() + " (con 2FA)";
    }
}
