package singleResponsibility.practice.srp;


public class UserService {
    public void createUser(String name, String email) {
        UserValidator validator = new UserValidator();
        if (validator.validateEmail(email)) {
            User user = new User(name, email);
            System.out.println("Usuario criado: " + user.getName());
        } else {
            System.out.println("Email é inválido.");
        }
    }
}
