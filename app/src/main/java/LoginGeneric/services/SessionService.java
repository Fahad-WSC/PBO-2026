package LoginGeneric.services;

import LoginGeneric.models.User;
import LoginGeneric.utils.Result;
import java.util.ArrayList;

public class SessionService {
    private final ArrayList<User> listUser = new ArrayList<>();

    public SessionService() {
        listUser.add(new User("Admin", "admin@mail.com", "admin123", "password123"));
        listUser.add(new User("Budi Utomo", "budi@mail.com", "budi", "budi123"));
        listUser.add(new User("Siti Aminah", "siti@mail.com", "siti", "siti123"));
        listUser.add(new User("Eko Prasetyo", "eko@mail.com", "eko", "eko123"));
        listUser.add(new User("Rani Wijaya", "rani@mail.com", "rani", "rani123"));
    }

    public Result<User> login(String username, String password) {
        for (User user : listUser) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return new Result<>(user);
            }
        }
        return new Result<>("User tidak ditemukan");
    }
}