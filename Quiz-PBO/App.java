import controllers.KendaraanController;
import views.KendaraanView;

public class App {
    public static void main(String[] args) {
        KendaraanController controller = new KendaraanController();
        KendaraanView view = new KendaraanView(controller);

        view.tampilkanMenuUtama();
    }
}