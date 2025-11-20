package service;

import model.User;
import java.util.Scanner;

public class InputUser {

    public User checkUser(User[] users) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите логин - ");
        String userName = scanner.nextLine();
        System.out.print("Введите пароль - ");
        String password = scanner.nextLine();

        // 3. проверка логина и пароля по "базе данных" - массив User[]
        // Если нашли в массиве пользователя с указанным Login, password, то возвращаем его, иначе return null;
        for (int i = 0; i < users.length; i++) {
            if (isUser(users[i], password, userName)) return users[i];
        }
        return null;
    }

    public boolean isUser(User user, String password, String userName) {
        boolean isTrue = user.getUserName().equals(userName)
                      && user.getPassword().equals(password);
        return isTrue;
    }
}
