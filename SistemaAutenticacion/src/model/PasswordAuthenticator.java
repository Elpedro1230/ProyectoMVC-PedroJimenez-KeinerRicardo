package model;

public class PasswordAuthenticator implements Authenticator {

    @Override
    public boolean authenticate(String username, String password) {
        // En un sistema real, esto verificaría en una base de datos
        System.out.println("Verificando usuario/contraseña...");

        // Simulamos usuarios válidos
        if ("admin".equals(username) && "1234".equals(password)) {
            System.out.println("Login correcto con usuario/contraseña");
            return true;
        }
        System.out.println("Usuario o contraseña incorrectos");
        return false;
    }

    @Override
    public String getMethodName() {
        return "Usuario/Contraseña";
    }
}
