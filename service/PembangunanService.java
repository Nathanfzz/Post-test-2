package service;

import model.Pembangunan;
import java.util.ArrayList;
import java.util.Scanner;

public class PembangunanService {
    private final ArrayList<Pembangunan> daftarPembangunan = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    // Tambah data dengan validasi input
    public void tambah() {
        System.out.println("\n>>> TAMBAH CATATAN <<<");

        String jenis = inputValid("Masukkan jenis pembangunan (Transportasi/Jalan): ");
        String alamat = inputValid("Masukkan alamat jalan: ");
        String tanggal = inputValid("Masukkan tanggal proyek (dd-mm-yyyy): ");
        String lamaKontrak = inputValid("Masukkan lama kontrak (misal: 12 bulan): ");
        String namaProyek = inputValid("Masukkan nama proyek: ");
        String status = inputValid("Masukkan status (Pembangunan/Perbaikan/Selesai): ");

        daftarPembangunan.add(new Pembangunan(jenis, alamat, tanggal, lamaKontrak, namaProyek, status));
        System.out.println("Catatan berhasil ditambahkan!");
    }

    public void lihat() {
        System.out.println("\n>>> DAFTAR PEMBANGUNAN/PERBAIKAN <<<");
        if (daftarPembangunan.isEmpty()) {
            System.out.println("Belum ada catatan!");
            return;
        }
        for (int i = 0; i < daftarPembangunan.size(); i++) {
            System.out.println("Data ke-" + (i+1));
            System.out.println(daftarPembangunan.get(i));
        }
    }

    public void ubah() {
        if (daftarPembangunan.isEmpty()) {
            System.out.println("Belum ada data!");
            return;
        }
        lihatNamaProyek();
        System.out.print("Pilih nomor data yang ingin diubah: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index > 0 && index <= daftarPembangunan.size()) {
            Pembangunan p = daftarPembangunan.get(index - 1);

            p.setJenis(inputValid("Jenis baru (lama: " + p.getJenis() + "): "));
            p.setAlamat(inputValid("Alamat baru (lama: " + p.getAlamat() + "): "));
            p.setTanggal(inputValid("Tanggal baru (lama: " + p.getTanggal() + "): "));
            p.setLamaKontrak(inputValid("Lama kontrak baru (lama: " + p.getLamaKontrak() + "): "));
            p.setNamaProyek(inputValid("Nama proyek baru (lama: " + p.getNamaProyek() + "): "));
            p.setStatus(inputValid("Status baru (lama: " + p.getStatus() + "): "));

            System.out.println("Data berhasil diubah!");
        } else {
            System.out.println("Nomor tidak valid!");
        }
    }

    public void hapus() {
        if (daftarPembangunan.isEmpty()) {
            System.out.println("Belum ada catatan!");
            return;
        }
        lihatNamaProyek();
        System.out.print("Pilih nomor catatan yang ingin dihapus: ");
        int index = scanner.nextInt();
        scanner.nextLine();

        if (index > 0 && index <= daftarPembangunan.size()) {
            daftarPembangunan.remove(index - 1);
            System.out.println("Catatan berhasil dihapus!");
        } else {
            System.out.println("Nomor tidak valid!");
        }
    }

    public void search() {
        if (daftarPembangunan.isEmpty()) {
            System.out.println("Belum ada catatan!");
            return;
        }
        System.out.print("Masukkan kata kunci nama proyek: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean ditemukan = false;

        for (Pembangunan p : daftarPembangunan) {
            if (p.getNamaProyek().toLowerCase().contains(keyword)) {
                System.out.println(p);
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            System.out.println("Data tidak ditemukan!");
        }
    }

    private void lihatNamaProyek() {
        for (int i = 0; i < daftarPembangunan.size(); i++) {
            System.out.println((i+1) + ". " + daftarPembangunan.get(i).getNamaProyek());
        }
    }

    private String inputValid(String pesan) {
        String input;
        do {
            System.out.print(pesan);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Input tidak boleh kosong!");
            }
        } while (input.isEmpty());
        return input;
    }
}
