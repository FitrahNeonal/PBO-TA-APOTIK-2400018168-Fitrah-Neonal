package gui;

import data.Database;
import model.Obat;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DaftarObatFrame extends JFrame {

    public DaftarObatFrame() {
        setTitle("Daftar Obat Apotek");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        // Kolom tabel
        String[] kolom = {
                "Kode", "Nama Obat", "Jenis", "Harga", "Stok"
        };

        DefaultTableModel model = new DefaultTableModel(kolom, 0);

        // Ambil data dari Database
        for (Obat o : Database.daftarObat) {
            Object[] data = {
                    o.getKode(),
                    o.getNama(),
                    o.getJenis(),
                    o.getHarga(),
                    o.getStok()
            };
            model.addRow(data);
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 20, 540, 280);
        add(scrollPane);

        JButton btnKembali = new JButton("Kembali");
        btnKembali.setBounds(230, 320, 120, 30);
        add(btnKembali);

        btnKembali.addActionListener(e -> dispose());

        setVisible(true);
    }
}