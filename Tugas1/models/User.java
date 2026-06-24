package models;

public abstract class User {
    public String nama; 
    public String email;
    public String password;
    public String status; 
    public TypeUser type;

    public User(String nama, String email, String password, String status, TypeUser type) {
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.status = status;
        this.type = type;
    }
}