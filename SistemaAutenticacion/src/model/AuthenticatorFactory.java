package model;

public class AuthenticatorFactory {

    public static Authenticator createAuthenticator(String method) {
        switch(method.toLowerCase()) {
            case "password":
                return new PasswordAuthenticator();
            case "google":
                return new GoogleAuthenticator();
            case "facebook":
                return new FacebookAuthenticator();
            default:
                throw new IllegalArgumentException("Método desconocido: " + method);
        }
    }
}
