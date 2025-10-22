// Main.java - Programa principal para probar todo
package main;
import controller.AuthController;
import view.AuthView;

public class Main {
    public static void main(String[] args) {
        System.out.println(" DEMOSTRACIÓN SISTEMA DE AUTENTICACIÓN");
        System.out.println("========================================\n");

        // 1. Inicializar el sistema
        AuthController controller = new AuthController();
        AuthView view = new AuthView(controller);

        // DEMOSTRACIÓN 1: Login normal con usuario/contraseña
        System.out.println("1. LOGIN NORMAL (Usuario/Contraseña):");
        view.showLoginScreen();
        controller.login("admin", "1234");  // Correcto
        controller.login("admin", "wrong"); // Incorrecto
        view.showSuccessMessage();

        // DEMOSTRACIÓN 2: Login con Google
        System.out.println("\n2. LOGIN CON GOOGLE:");
        controller.setAuthenticationMethod("google");
        view.showLoginScreen();
        controller.login("usuario@gmail.com", "google-token-123");
        view.showSuccessMessage();

        // DEMOSTRACIÓN 3: Login con Facebook
        System.out.println("\n3. LOGIN CON FACEBOOK:");
        controller.setAuthenticationMethod("facebook");
        view.showLoginScreen();
        controller.login("usuario@facebook.com", "wrong-token"); // Token incorrecto
        controller.login("usuario@facebook.com", "fb-token-456"); // Correcto
        view.showSuccessMessage();

        // DEMOSTRACIÓN 4: Con límite de intentos
        System.out.println("\n4. LOGIN CON LÍMITE DE INTENTOS (3 máximo):");
        controller.setAuthenticationMethod("password");
        controller.addAttemptLimit(3);
        view.showLoginScreen();

        // Intentos fallidos
        controller.login("admin", "wrong1");
        controller.login("admin", "wrong2");
        controller.login("admin", "wrong3");
        controller.login("admin", "wrong4"); // Debería bloquearse

        // DEMOSTRACIÓN 5: Con verificación en dos pasos
        System.out.println("\n5. LOGIN CON VERIFICACIÓN EN DOS PASOS:");
        controller.setAuthenticationMethod("google");
        controller.addTwoFactorAuth();
        view.showLoginScreen();
        controller.login("usuario@gmail.com", "google-token-123");
        view.showSuccessMessage();

        System.out.println("\n DEMOSTRACIÓN COMPLETADA!");
    }
}
