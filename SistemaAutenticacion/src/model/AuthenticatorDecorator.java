package model;

public abstract class AuthenticatorDecorator implements Authenticator {
    protected Authenticator decoratedAuthenticator;

    public AuthenticatorDecorator(Authenticator authenticator) {
        this.decoratedAuthenticator = authenticator;
    }

    @Override
    public boolean authenticate(String username, String credential) {
        return decoratedAuthenticator.authenticate(username, credential);
    }

    @Override
    public String getMethodName() {
        return decoratedAuthenticator.getMethodName();
    }
}
