import java.util.ArrayList;

class User {
    String name;
    String email;
    String role;
}

class UserManager {
    ArrayList<User> users = new ArrayList<>();

    void modifyUser(int index, User u, int type) {

        if (u == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        if (type ==1) {
            users.add(u);
            System.out.println("User added");
        }
        else if(type ==2) {
            users.set(index, u);
            System.out.println("Users updated");
        }

        else {
                users.remove(u);
                System.out.println("User removed");
            }
        }
}
public class Module_02_PW {
    public static void main (String[] args) {
        User u = new User();
        u.name = "Gandalf";
        u.email = "grey.gan@gmail.com";
        u.role = "Magician";

        User u2 = new User();
        u2.name = "Dumbledore";
        u2.email = "lemon.candy@gmail.com";
        u2.role = "Head teacher";

        User uUpdated = new User();
        uUpdated.name = "Gandalf The White";
        uUpdated.email = "grey.gan@gmail.com";
        uUpdated.role = "Archmage";

        UserManager manager = new UserManager();

        manager.modifyUser(0, u, 1);
        manager.modifyUser(0, uUpdated, 2);
    }
}













