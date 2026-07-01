import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {
       private JTextField txtUsername;
       private JPasswordField txtPassword;
       private JLabel lblError;
       private JButton btnLogin;

       public LoginPanel(ActionListener loginAction){
        setLayout(new BorderLayout());
        JPanel formCenterPanel = new JPanel(new GridLayout(5 , 1 ,5 , 5));
        
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row1.add(new JLabel("Username:"));
        txtUsername = new JTextField(20);
        row1.add(txtUsername);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        row2.add(new JLabel("Password:"));
        txtPassword = new JPasswordField(20);
        row2.add(txtPassword);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        lblError = new JLabel("");
        lblError.setForeground(Color.RED);
        row3.add(lblError);

        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnLogin = new JButton("Login");
        btnLogin.addActionListener(loginAction);
        row4.add(btnLogin);

        formCenterPanel.add(row1);
        formCenterPanel.add(row2);
        formCenterPanel.add(row3);
        formCenterPanel.add(row4);

        add(formCenterPanel, BorderLayout.CENTER);
       }

       public String getUsername() {
        return txtUsername.getText();
       }

       public String getPassword() {
        return new String(txtPassword.getPassword());
       }

       public void setErrorMessage(String message) {
        lblError.setText(message);
       }
}