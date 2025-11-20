package service;

import model.User;

/**
 * Описываем основной сценарий работы программы
 * В зависимости от роли
 */

public class Program {
    public void doProgram(User user) {
        // Если роль "ADMIN" - показываем "Добро пожаловать администратор"
        // если же "USER" - "Добро пожаловать пользователь"
        if (user.getRole().equals("ADMIN")) {
            System.out.println("Добро пожаловать администратор!");
        } else if (user.getRole().equals("USER")) {
            System.out.println("Добро пожаловать пользователь!");
        }
    }
}
