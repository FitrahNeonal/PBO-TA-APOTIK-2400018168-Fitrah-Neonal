package gui;

import javax.swing.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("Menu Admin");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnDaftarObat = new JButton("Daftar Obat");
        btnDaftarObat.setBounds(100, 40, 200, 30);
        add(btnDaftarObat);
        btnDaftarObat.addActionListener(e -> {
            new DaftarObatFrame();
        });
        JButton btnTambah = new JButton("Tambah Obat");
        btnTambah.setBounds(100, 80, 200, 30);
        add(btnTambah);
        btnTambah.addActionListener(e -> {
            new TambahObatFrame();
        });
        JButton btnRestok = new JButton("Restok Obat");
        btnRestok.setBounds(100, 120, 200, 30);
        add(btnRestok);
        btnRestok.addActionListener(e -> {
            new RestokObatFrame();
        });
        JButton btnDataPembelian = new JButton("Data Pembelian");
        btnDataPembelian.setBounds(100, 160, 200, 30);
        add(btnDataPembelian);
        btnDataPembelian.addActionListener(e -> {
            new DataPembelianFrame();
        });
        JButton btnHapus = new JButton("Hapus Obat");
        btnHapus.setBounds(100, 200, 200, 30);
        add(btnHapus);
        btnHapus.addActionListener(e -> {
            new HapusObatFrame();
        });
        JButton btnKeluar = new JButton("Logout");
        btnKeluar.setBounds(100, 240, 200, 30);
        add(btnKeluar);

        btnKeluar.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}