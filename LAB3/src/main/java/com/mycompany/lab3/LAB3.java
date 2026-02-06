/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lab3;

import com.mycompany.lab3.controllers.MainController;
import com.mycompany.lab3.controllers.MenuController;

/**
 *
 * @author MSI
 */
public class LAB3 {
    public static void main(String[] args) {
        MainController mainController = new MainController();
        MenuController menuController = new MenuController(mainController);

        // Load data from files
        mainController.loadData();

        // Main menu
        boolean running = true;
        while (running) {
            menuController.displayMainMenu();
            int choice = mainController.getIntInput("Enter your choice: ");

            if (choice == 5) {
                running = menuController.exitProgram();
            } else {
                menuController.handleMainMenuChoice(choice);
            }
        }

        mainController.closeScanner();
    }

}
