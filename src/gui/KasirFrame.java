package gui;

import javax.swing.*;

public class KasirFrame extends JFrame {

    public KasirFrame() {
        setTitle("Menu Kasir");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnDaftarObat = new JButton("Daftar Obat");
        btnDaftarObat.setBounds(100, 50, 200, 30);
        add(btnDaftarObat);

        JButton btnBeli = new JButton("Beli Obat");
        btnBeli.setBounds(100, 100, 200, 30);
        add(btnBeli);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBounds(100, 160, 200, 30);
        add(btnLogout);

        // ACTION
        btnDaftarObat.addActionListener(e -> {
            new DaftarObatFrame();
        });

        btnBeli.addActionListener(e -> {
            new BeliObatFrame(); // nanti kita buat
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}