package model;

public interface Authenticator {
    boolean authenticate(String username, String credential);
    String getMethodName();
}
