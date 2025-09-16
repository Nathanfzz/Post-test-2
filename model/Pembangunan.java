/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author asus GK
 */

public class Pembangunan {
    private String jenis;
    private String alamat;
    private String tanggal;
    private String lamaKontrak;
    private String namaProyek;
    private String status;

    // Constructor
    public Pembangunan(String jenis, String alamat, String tanggal,
                       String lamaKontrak, String namaProyek, String status) {
        this.jenis = jenis;
        this.alamat = alamat;
        this.tanggal = tanggal;
        this.lamaKontrak = lamaKontrak;
        this.namaProyek = namaProyek;
        this.status = status;
    }

    // Getter dan Setter
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getTanggal() { return tanggal; }
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }

    public String getLamaKontrak() { return lamaKontrak; }
    public void setLamaKontrak(String lamaKontrak) { this.lamaKontrak = lamaKontrak; }

    public String getNamaProyek() { return namaProyek; }
    public void setNamaProyek(String namaProyek) { this.namaProyek = namaProyek; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Nama Proyek: " + namaProyek +
                "\nJenis: " + jenis +
                "\nAlamat: " + alamat +
                "\nTanggal: " + tanggal +
                "\nLama Kontrak: " + lamaKontrak +
                "\nStatus: " + status + "\n";
    }
}
