package pbo;

public abstract class User {
    public String email;
    public String password;
    public boolean status;
    public UserType type;

    public User(String email, String password, boolean status, UserType type) {
        this.email = email;
        this.password = password;
        this.status = status;
        this.type = type;
    }
}