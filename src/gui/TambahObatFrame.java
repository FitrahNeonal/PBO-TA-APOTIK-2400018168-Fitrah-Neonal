package gui;

import data.Database;
import model.*;

import javax.swing.*;

public class TambahObatFrame extends JFrame {

    public TambahObatFrame() {
        setTitle("Tambah Obat");
        setSize(400, 420);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblKode = new JLabel("Kode Obat");
        lblKode.setBounds(30, 30, 100, 25);
        add(lblKode);
        JTextField tfKode = new JTextField();
        tfKode.setBounds(150, 30, 200, 25);
        add(tfKode);
        JLabel lblNama = new JLabel("Nama Obat");
        lblNama.setBounds(30, 70, 100, 25);
        add(lblNama);
        JTextField tfNama = new JTextField();
        tfNama.setBounds(150, 70, 200, 25);
        add(tfNama);
        JLabel lblJenis = new JLabel("Jenis Obat");
        lblJenis.setBounds(30, 110, 100, 25);
        add(lblJenis);
        JComboBox<String> cbJenis = new JComboBox<>(
                new String[]{"Obat Bebas", "Obat Resep", "Obat Keras"}
        );
        cbJenis.setBounds(150, 110, 200, 25);
        add(cbJenis);
        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setBounds(30, 150, 100, 25);
        add(lblHarga);
        JTextField tfHarga = new JTextField();
        tfHarga.setBounds(150, 150, 200, 25);
        add(tfHarga);
        JLabel lblStok = new JLabel("Stok");
        lblStok.setBounds(30, 190, 100, 25);
        add(lblStok);
        JTextField tfStok = new JTextField();
        tfStok.setBounds(150, 190, 200, 25);
        add(tfStok);
        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(80, 260, 100, 30);
        add(btnSimpan);
        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(200, 260, 100, 30);
        add(btnBatal);

        // ACTION
        btnSimpan.addActionListener(e -> {
            try {
                String kode = tfKode.getText();
                String nama = tfNama.getText();
                String jenis = cbJenis.getSelectedItem().toString();
                int harga = Integer.parseInt(tfHarga.getText());
                int stok = Integer.parseInt(tfStok.getText());

                Obat obat;
                if (jenis.equals("Obat Bebas")) {
                    obat = new ObatBebas(kode, nama, harga, stok, "Bebas");
                } else if (jenis.equals("Obat Resep")) {
                    obat = new ObatResep(kode, nama, harga, stok, "Bebas", "-");
                } else {
                    obat = new ObatKeras(kode, nama, harga, stok, "Bebas");
                }
                Database.daftarObat.add(obat);

                JOptionPane.showMessageDialog(this,
                        "Obat berhasil ditambahkan!");

                dispose();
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