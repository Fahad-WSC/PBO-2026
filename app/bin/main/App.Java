import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContainer;
    private LoginPanel loginPanel;
    private MahasiswaPanel mahasiswaPanel;
    
    public App() {
        setTitle("Aplikasi Data Mahasiswa");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        loginPanel = new LoginPanel(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = loginPanel.getUsername();
                String pass = loginPanel.getPassword();

                if (user.equals("admin") && pass.equals("admin123")) {
                    loginPanel.setError("");
                    cardLayout.show(mainContainer, "MAHASISWA_PAGE"); // fungsi menukar halaman dari dokumen
                } else {
                    loginPanel.setError("Username atau Password salah!");
                }
            }
        });

        mahasiswaPanel = new MahasiswaPanel();

        mainContainer.add(loginPanel, "LOGIN_PAGE");
        mainContainer.add(mahasiswaPanel, "MAHASISWA_PAGE");

        add(mainContainer);
        cardLayout.show(mainContainer, "LOGIN_PAGE");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new App().setVisible(true);
            }
        });
    }
}
