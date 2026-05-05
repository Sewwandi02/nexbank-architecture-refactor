package app;

import controller.WelcomeScreenController;
import view.*;

public class Main {
    public static void main(String[] args) {
        WelcomeScreenView view = new WelcomeScreenView();
        new WelcomeScreenController(view);
    }
}
