package model;

public class FacebookAuthenticator implements Authenticator {

    @Override
    public boolean authenticate(String email, String token) {
        System.out.println("Verificando con Google...");

        // Simulamos autenticación con Google
        if (email.contains("@gmail.com") && "google-token-123".equals(token)) {
            System.out.println("Login correcto con Google");
            return true;
        }
        System.out.println("Autenticación Google fallida");
        return false;
    }

    @Override
    public String getMethodName() {
        return "Google";
    }
}
