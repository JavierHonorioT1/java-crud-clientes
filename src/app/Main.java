package app;

import java.util.NoSuchElementException;
import vista.Menu;

public class Main {

    public static void main(String[] args) {

        Menu menu = new Menu();

        try {
            menu.mostrarMenu();
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando el programa");
        }
    }
}