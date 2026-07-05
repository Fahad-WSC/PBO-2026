package EmailSender.services;

public class EmailSenderService {

    public String send(String to, String subject, String content) {
        if (subject.equals("fail")) {
            return "Email gagal dikirim!";
        }

        if (content.equals("virus")) {
            return "Email mengandung virus!";
        }
        return "Success";
    }
}