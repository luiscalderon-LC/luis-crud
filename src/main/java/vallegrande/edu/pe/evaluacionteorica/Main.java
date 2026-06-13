package vallegrande.edu.pe.evaluacionteorica;

import vallegrande.edu.pe.evaluacionteorica.controller.LoginController;
import vallegrande.edu.pe.evaluacionteorica.view.LoginView;

public class Main {

    public static void main(String[] args) {
        LoginView login = new LoginView();
        new LoginController(login);
        login.setVisible(true);
    }
}