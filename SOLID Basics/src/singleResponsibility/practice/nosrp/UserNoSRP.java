package singleResponsibility.practice.nosrp;


public class UserNoSRP {
    private String name;
    private String email;

    public UserNoSRP(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public UserNoSRP() {}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean validateEmail(String email) {
        return email.contains("@");
    }

    public void createUser(String name, String email) {
        if (validateEmail(email)) {
            UserNoSRP user = new UserNoSRP(name, email);
            System.out.println("Usuario criado: " + user.getName());
        } else {
            System.out.println("Email é inválido.");
        }
    }
}
