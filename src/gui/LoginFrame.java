package gui;

import javax.swing.*;
import data.Database;
import user.User;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("Login Apotek");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        // usn
        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(30, 30, 80, 25);
        add(lblUser);

        txtUsername = new JTextField();
        txtUsername.setBounds(120, 30, 170, 25);
        add(txtUsername);
        // pass
        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 70, 80, 25);
        add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(120, 70, 170, 25);
        add(txtPassword);
        // tombol login
        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(120, 120, 100, 30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

        setVisible(true);
    }

    private void login() {
        String u = txtUsername.getText();
        String p = new String(txtPassword.getPassword());

        User user = Database.cariUser(u, p);

        if (user == null) {
            JOptionPane.showMessageDialog(this,
                    "Username atau password salah!");
            return;
        }

        JOptionPane.showMessageDialog(this,
                "Login berhasil!");

        dispose(); // tutup login

        if (user instanceof user.Admin) {
            new AdminFrame();
        } else {
            new KasirFrame();
        }
    }
}