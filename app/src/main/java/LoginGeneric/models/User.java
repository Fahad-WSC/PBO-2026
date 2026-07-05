package LoginGeneric.models;

public class User {
    private final String nama;
    private final String email;
    private final String username;
    private final String password;

    public User(String nama, String email, String username, String password) {
        this.nama = nama;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    public String getNama() { 
        return nama;
     }
    public String getEmail() { 
        return email; 
    }
    public String getUsername() { 
        return username; 
    }
    public String getPassword() { 
        return password; 
    }
}