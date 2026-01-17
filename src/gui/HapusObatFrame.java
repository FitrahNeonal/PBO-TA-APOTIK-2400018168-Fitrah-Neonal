package gui;

import data.Database;
import model.Obat;

import javax.swing.*;

public class HapusObatFrame extends JFrame {

    public HapusObatFrame() {
        setTitle("Hapus Obat");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblObat = new JLabel("Pilih Obat");
        lblObat.setBounds(30, 40, 100, 25);
        add(lblObat);
        JComboBox<String> cbObat = new JComboBox<>();
        cbObat.setBounds(150, 40, 200, 25);
        add(cbObat);
        // isi combo box dari database
        for (Obat o : Database.daftarObat) {
            cbObat.addItem(o.getNama());
        }

        JButton btnHapus = new JButton("Hapus");
        btnHapus.setBounds(80, 120, 100, 30);
        add(btnHapus);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(200, 120, 100, 30);
        add(btnBatal);

        btnHapus.addActionListener(e -> {
            String namaObat = cbObat.getSelectedItem().toString();

            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Yakin ingin menghapus obat " + namaObat + "?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );
            if (konfirmasi == JOptionPane.YES_OPTION) {

                Database.daftarObat.removeIf(
                        o -> o.getNama().equalsIgnoreCase(namaObat)
                );

                JOptionPane.showMessageDialog(this,
                        "Obat berhasil dihapus");

                dispose();
            }
        });
        btnBatal.addActionListener(e -> dispose());

        setVisible(true);
    }
}