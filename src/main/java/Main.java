import model.User;
import service.InputUser;
import service.Program;

public class Main {
    public static void main(String[] args) {
        InputUser inputUser = new InputUser();
        User user = inputUser.checkUser(User.getAll());

        if (user == null) {
            System.out.println("Введён неверный логин или пароль");
            return;
        }

        Program program = new Program();
        program.doProgram(user);
    }
}
