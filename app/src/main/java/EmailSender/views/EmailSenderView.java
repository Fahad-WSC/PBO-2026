package EmailSender.views;

import EmailSender.controllers.EmailSenderController;
import java.util.Scanner;

public class EmailSenderView {
    private final EmailSenderController controller = new EmailSenderController();
    private final Scanner scanner = new Scanner(System.in);

    public void tampilkanMenu() {
        System.out.println("=== APLIKASI EMAIL SENDER ===");
        
        System.out.print("Masukkan Email Tujuan (To)   : ");
        String to = scanner.nextLine();
        
        System.out.print("Masukkan Subjek (Subject)     : ");
        String subject = scanner.nextLine();
        
        System.out.print("Masukkan Konten (Content)     : ");
        String content = scanner.nextLine();

        
        String hasil = controller.sendEmail(to, subject, content);

        if (hasil.equals("Success")) {
            System.out.println("Success");
        } else {
            System.out.println("Error: " + hasil);
        }
    }
}