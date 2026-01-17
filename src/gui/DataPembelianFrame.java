package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.BufferedReader;
import java.io.FileReader;

public class DataPembelianFrame extends JFrame {

    DefaultTableModel model;

    public DataPembelianFrame() {
        setTitle("Data Pembelian");
        setSize(900, 400);
        setLocationRelativeTo(null);

        String[] kolom = {
                "Tanggal", "Nama Pasien", "Umur", "Kelamin",
                "Alamat", "Keluhan", "Obat", "Jumlah", "Harga"
        };

        model = new DefaultTableModel(kolom, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        add(sp);

        loadData();

        setVisible(true);
    }

    void loadData() {
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("data_pembelian.txt"));

            String line;
            String tanggal = "", nama = "", umur = "", jk = "",
                    alamat = "", keluhan = "", obat = "", jumlah = "", harga = "";

            while ((line = br.readLine()) != null) {
                if (line.startsWith("Tanggal")) tanggal = line.split(": ")[1];
                else if (line.startsWith("Nama Pasien")) nama = line.split(": ")[1];
                else if (line.startsWith("Umur")) umur = line.split(": ")[1];
                else if (line.startsWith("Jenis Kelamin")) jk = line.split(": ")[1];
                else if (line.startsWith("Alamat")) alamat = line.split(": ")[1];
                else if (line.startsWith("Keluhan")) keluhan = line.split(": ")[1];
                else if (line.startsWith("Obat")) obat = line.split(": ")[1];
                else if (line.startsWith("Jumlah")) jumlah = line.split(": ")[1];
                else if (line.startsWith("Total")) harga = line.split(": ")[1];
                else if (line.startsWith("---")) {
                    model.addRow(new Object[]{
                            tanggal, nama, umur, jk,
                            alamat, keluhan, obat, jumlah, harga
                    });
                }
            }
            br.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal membaca data pembelian");
        }
    }
}