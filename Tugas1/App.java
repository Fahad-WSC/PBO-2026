import views.AkademikView;
import controllers.AkademikController;

public class App {
    public static void main(String[] args) {
        AkademikView view = new AkademikView();
        AkademikController controller = new AkademikController(view);
        controller.start();
    }
}