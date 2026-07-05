package EmailSender.controllers;

import EmailSender.services.EmailSenderService;

public class EmailSenderController {
    private final EmailSenderService service = new EmailSenderService();

    public String sendEmail(String to, String subject, String content) {
        if (!to.contains("@")) {
            return "Format email salah (harus mengandung karakter '@')!";
        }
        if (subject.isEmpty()) {
            return "Subject tidak boleh kosong!";
        }
        if (content.isEmpty()) {
            return "Content tidak boleh kosong!";
        }
        return service.send(to, subject, content);
    }
}