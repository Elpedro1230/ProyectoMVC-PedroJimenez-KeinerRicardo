// AuthView.java - La interfaz de usuario (simulada)
package view;
import controller.AuthController;

public class AuthView {
    private AuthController controller;

    public AuthView(AuthController controller) {
        this.controller = controller;
    }

    public void showLoginScreen() {
        System.out.println("==========================================");
        System.out.println("          SISTEMA DE AUTENTICACIÓN       ");
        System.out.println("==========================================");
        System.out.println("Método actual: " + controller.getCurrentMethod());
        System.out.println("==========================================");
    }

    public void showSuccessMessage() {
        System.out.println(" ¡LOGIN EXITOSO! Bienvenido al sistema.");
    }

    public void showErrorMessage() {
        System.out.println(" Login fallido. Por favor intenta nuevamente.");
    }

    public void showFeatureAdded(String feature) {
        System.out.println(" Característica añadida: " + feature);
    }
}
