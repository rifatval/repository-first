package model;

public class User {
    private String userName;
    private String password;
    private String role;

    // Определяем конструктор
    public User() {}
    public User(String userName, String password, String role) {
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    // Стандартный геттер getИмяАтрибута
    public String getUserName() {
        return userName;
    }
    public String getPassword() {
        return password;
    }
    public String getRole() {
        return role;
    }

    public static User[] getAll() {
        // Заполнить и вернуть всех пользователей (3-4)
        User[] users = new User[]{
                new User("Рифат", "лувр", "ADMIN"),
                new User("Роберт", "7182", "USER"),
                new User("Саня", "пароль", "USER"),
                new User("Борис", "Трушин", "USER")
        };
        return users;
    }
}
