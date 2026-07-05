package LoginGeneric.views;

import LoginGeneric.controllers.SessionController;
import LoginGeneric.models.User;
import LoginGeneric.utils.Result;
import java.util.Scanner;

public class SessionView {
    private final SessionController controller = new SessionController();
    private final Scanner scanner = new Scanner(System.in);

    public void tampilkanMenu() {
        while (true) {
            System.out.println("1. Login");
            System.out.println("2. Get User Info");
            System.out.println("3. Logout");
            System.out.println("4. Keluar");
            System.out.print("Pilih opsi: ");
            
            int pilihan = Integer.parseInt(scanner.nextLine());

            if (pilihan == 1) {
                prosesLogin();
            } else if (pilihan == 2) {
                prosesGetUserInfo();
            } else if (pilihan == 3) {
                prosesLogout();
            } else if (pilihan == 4) {
                System.out.println("Keluar program.");
                break;
            } else {
                System.out.println("Pilihan salah!");
            }
        }
    }

    private void prosesLogin() {
        System.out.print("Masukkan Username: ");
        String username = scanner.nextLine();
        System.out.print("Masukkan Password: ");
        String password = scanner.nextLine();

        Result<String> res = controller.login(username, password);

        if (res.isSuccess()) {
            System.out.println("Success: " + res.getData());
        } else {
            System.out.println("Error: " + res.getErrorMessage());
        }
    }

    private void prosesGetUserInfo() {
        Result<User> res = controller.getUserInfo();

        if (res.isSuccess()) {
            User u = res.getData();
            System.out.println("Success: Detail User Saat Ini -> Nama: " + u.getNama() + ", Email: " + u.getEmail());
        } else {
            System.out.println("Error: " + res.getErrorMessage());
        }
    }

    private void prosesLogout() {
        Result<String> res = controller.logout();

        if (res.isSuccess()) {
            System.out.println("Success: Berhasil logout!");
        } else {
            System.out.println("Error: " + res.getErrorMessage());
        }
    }
}