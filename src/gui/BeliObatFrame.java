package gui;

import data.Database;
import model.*;
import transaksi.Pembelian;
import utils.FileUtils;

import javax.swing.*;
import java.time.LocalDateTime;

public class BeliObatFrame extends JFrame {

    public BeliObatFrame() {
        setTitle("Beli Obat");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setLayout(null);

        // ===== DATA PASIEN =====
        JLabel lblNama = new JLabel("Nama Pasien");
        lblNama.setBounds(30, 20, 120, 25);
        add(lblNama);
        JTextField tfNama = new JTextField();
        tfNama.setBounds(170, 20, 260, 25);
        add(tfNama);
        JLabel lblUmur = new JLabel("Umur");
        lblUmur.setBounds(30, 60, 120, 25);
        add(lblUmur);
        JTextField tfUmur = new JTextField();
        tfUmur.setBounds(170, 60, 260, 25);
        add(tfUmur);
        JLabel lblJK = new JLabel("Jenis Kelamin");
        lblJK.setBounds(30, 100, 120, 25);
        add(lblJK);
        JComboBox<String> cbJK = new JComboBox<>(new String[]{"Laki-laki", "Perempuan"});
        cbJK.setBounds(170, 100, 260, 25);
        add(cbJK);
        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(30, 140, 120, 25);
        add(lblAlamat);
        JTextField tfAlamat = new JTextField();
        tfAlamat.setBounds(170, 140, 260, 25);
        add(tfAlamat);
        JLabel lblKeluhan = new JLabel("Keluhan");
        lblKeluhan.setBounds(30, 180, 120, 25);
        add(lblKeluhan);
        JTextField tfKeluhan = new JTextField();
        tfKeluhan.setBounds(170, 180, 260, 25);
        add(tfKeluhan);

        // ===== OBAT =====
        JLabel lblObat = new JLabel("Pilih Obat");
        lblObat.setBounds(30, 230, 120, 25);
        add(lblObat);

        JComboBox<String> cbObat = new JComboBox<>();
        cbObat.setBounds(170, 230, 260, 25);
        add(cbObat);

        for (Obat o : Database.daftarObat) {
            cbObat.addItem(o.getNama());
        }

        JLabel lblJumlah = new JLabel("Jumlah Beli");
        lblJumlah.setBounds(30, 270, 120, 25);
        add(lblJumlah);

        JTextField tfJumlah = new JTextField();
        tfJumlah.setBounds(170, 270, 260, 25);
        add(tfJumlah);

        JButton btnBeli = new JButton("Beli");
        btnBeli.setBounds(120, 340, 100, 35);
        add(btnBeli);

        JButton btnBatal = new JButton("Batal");
        btnBatal.setBounds(260, 340, 100, 35);
        add(btnBatal);

        // ===== ACTION =====
        btnBeli.addActionListener(e -> {
            try {
                String nama = tfNama.getText();
                int umur = Integer.parseInt(tfUmur.getText());
                String jk = cbJK.getSelectedItem().toString();
                String alamat = tfAlamat.getText();
                String keluhan = tfKeluhan.getText();

                String namaObat = cbObat.getSelectedItem().toString();
                int jumlah = Integer.parseInt(tfJumlah.getText());

                Obat obatDipilih = null;
                for (Obat o : Database.daftarObat) {
                    if (o.getNama().equalsIgnoreCase(namaObat)) {
                        obatDipilih = o;
                        break;
                    }
                }

                if (obatDipilih == null) {
                    JOptionPane.showMessageDialog(this, "Obat tidak ditemukan!");
                    return;
                }

                if (jumlah <= 0 || jumlah > obatDipilih.getStok()) {
                    JOptionPane.showMessageDialog(this, "Jumlah tidak valid!");
                    return;
                }

                // VALIDASI OBAT KERAS
                if (obatDipilih instanceof ObatKeras && umur < 18) {
                    JOptionPane.showMessageDialog(this,
                            "Obat keras hanya untuk umur 18+!");
                    return;
                }
                double total = obatDipilih.getHarga() * jumlah;
                obatDipilih.setStok(obatDipilih.getStok() - jumlah);

                // SIMPAN KE FILE
                String tanggal = LocalDateTime.now().toString();
                Pasien pasien = new Pasien(nama, umur, jk, alamat, keluhan, tanggal);
                Pembelian pembelian = new Pembelian(pasien, obatDipilih, jumlah, total, tanggal);
                Database.dataPembelian.add(pembelian);
                FileUtils.saveToFile();

                JOptionPane.showMessageDialog(this,
                        "Pembelian berhasil!\nTotal: Rp " + total);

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