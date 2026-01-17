package model;

public class ObatResep extends Obat{
    private String namaDokter;

    public ObatResep(String kode, String nama, double harga, int stok, String jenis, String namaDokter) {
        super(kode, nama, harga, stok, jenis);
        this.namaDokter = namaDokter;
    }
}