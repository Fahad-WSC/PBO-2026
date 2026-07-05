package LoginGeneric.controllers;

import LoginGeneric.models.User;
import LoginGeneric.services.SessionService;
import LoginGeneric.utils.Result;

public class SessionController {
    private final SessionService service = new SessionService();
    private User session = null;

    public Result<String> login(String username, String password) {
        if (session != null) {
            return new Result<>("Sudah login, silahkan logout lebih dahulu");
        }

        Result<User> hasilService = service.login(username, password);

        if (hasilService.isSuccess()) {
            this.session = hasilService.getData();
            return new Result<>("Login Berhasil!");
        } else {
            return new Result<>(hasilService.getErrorMessage());
        }
    }

    public Result<User> getUserInfo() {
        if (session == null) {
            return new Result<>("Silahkan login dulu");
        }
        return new Result<>(session);
    }

    public Result<String> logout() {
        if (session == null) {
            return new Result<>("Silahkan login dulu");
        }
        this.session = null;
        return new Result<>("Success");
    }
}