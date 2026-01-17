package gui;

import data.Database;
import model.Obat;

import javax.swing.*;

public class RestokObatFrame extends JFrame {

    public RestokObatFrame() {
        setTitle("Restok Obat");
        setSize(400, 300);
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

        JLabel lblJumlah = new JLabel("Jumlah Tambah");
        lblJumlah.setBounds(30, 90, 120, 25);
        add(lblJumlah);

        JTextField tfJumlah = new JTextField();
        tfJumlah.setBounds(150, 90, 200, 25);
        add(tfJumlah);

        JButton btnRestok = new JButton("Restok");
        btnRestok.setBounds(80, 160, 100, 30);
        add(btnRestok);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(200, 160, 100, 30);
        add(btnBatal);

        btnRestok.addActionListener(e -> {
            try {
                String namaObat = cbObat.getSelectedItem().toString();
                int tambah = Integer.parseInt(tfJumlah.getText());

                if (tambah <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Jumlah harus lebih dari 0!");
                    return;
                }
                for (Obat o : Database.daftarObat) {
                    if (o.getNama().equalsIgnoreCase(namaObat)) {
                        o.setStok(o.getStok() + tambah);
                        JOptionPane.showMessageDialog(this,
                                "Stok berhasil ditambahkan!");
                        dispose();
                        return;
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Input tidak valid!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBatal.addActionListener(e -> dispose());

        setVisible(true);
    }
}