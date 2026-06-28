/*
 * Tugas Kelompok ke-2
 * Mata Kuliah : Data Structures and Algorithm Analysis
 *
 * Group 4
 * 1. ALDO FERNANDO SUPRIYADI - 2902791390
 * 2. FATHUR RAHMAN - 2902775405
 * 3. NAFILAH ARIFAH SIREGAR - 2902772233
 * 4. SECTIO FATKHUL AMRULLOH HAQ - 2902789165
 * 5. MUHAMMAD AKHYA FAJAR - 2902795634
 */

import java.util.Scanner;

public class PlaylistArray {

    static Lagu[] playlist = new Lagu[10];
    static int jumlahLagu = 0;
    static Scanner input = new Scanner(System.in);

    // Traversal (menampilkan seluruh lagu yang tersimpan dalam playlist)
    static void tampilkanSemuaLagu() {
        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong.");
        } else {
            System.out.println("Daftar lagu saat ini:");

            for (int i = 0; i < jumlahLagu; i++) {
                System.out.print((i + 1) + ". ");
                playlist[i].tampilkanInfo();
            }
        }
    }

    // Fungsi utama program
    public static void main(String[] args) {

        // Data awal sebagai contoh isi playlist
        playlist[0] = new Lagu("Perfect", "Ed Sheeran", 4.23);
        playlist[1] = new Lagu("Shivers", "Ed Sheeran", 3.50);
        playlist[2] = new Lagu("Yellow", "Coldplay", 4.10);

        jumlahLagu = 3;

        int pilihan;

        // Menampilkan menu utama
        do {
            System.out.println("\n=== MENU PLAYLIST MUSIK ===");
            System.out.println("1. Tampilkan semua lagu");
            System.out.println("2. Tambah lagu baru");
            System.out.println("3. Hapus lagu berdasarkan judul");
            System.out.println("4. Cari lagu berdasarkan judul");
            System.out.println("5. Urutkan berdasarkan durasi");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tampilkanSemuaLagu();
                    break;

                case 2:
                    tambahLagu();
                    break;

                case 3:
                    hapusLagu();
                    break;

                case 4:
                    cariLagu();
                    break;

                case 5:
                    urutkanLaguBerdasarkanDurasi();
                    break;

                case 6:
                    System.out.println("Terima kasih telah menggunakan Playlist Musik.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Silakan coba lagi.");
            }

        } while (pilihan != 6);

        input.close();
    }

    // Insertion (menambahkan lagu ke dalam playlist)
    static void tambahLagu() {

        // Validasi apakah playlist sudah penuh
        if (jumlahLagu >= playlist.length) {
            System.out.println("Gagal menambah lagu! Playlist sudah penuh (Maksimal " + playlist.length + " lagu).");
            return;
        }

        // Mengambil input dari pengguna
        System.out.print("Masukkan judul lagu : ");
        String judul = input.nextLine();

        System.out.print("Masukkan artis      : ");
        String artis = input.nextLine();

        System.out.print("Masukkan durasi (menit): ");
        double durasi = input.nextDouble();
        input.nextLine();

        // Menyimpan objek Lagu ke dalam array pada indeks jumlahLagu
        playlist[jumlahLagu] = new Lagu(judul, artis, durasi);

        // Menambah jumlah lagu dalam playlist
        jumlahLagu++;

        System.out.println("Lagu berhasil ditambahkan!");

        // Menampilkan playlist setelah penambahan lagu
        System.out.println();
        tampilkanSemuaLagu();
    }

    // Deletion (menghapus lagu berdasarkan judul)
    static void hapusLagu() {

        boolean ditemukan = false;

        // Meminta pengguna memasukkan judul lagu yang ingin dihapus
        System.out.print("Masukkan lagu yang ingin dihapus: ");
        String judulDihapus = input.nextLine();

        // Mencari lagu yang akan dihapus
        for (int i = 0; i < jumlahLagu; i++) {

            if (playlist[i].getJudul().equalsIgnoreCase(judulDihapus)) {

                // Menggeser elemen array agar data tetap rapat
                for (int j = i; j < jumlahLagu - 1; j++) {
                    playlist[j] = playlist[j + 1];
                }

                // Mengurangi jumlah lagu
                jumlahLagu--;
                playlist[jumlahLagu] = null;

                System.out.println("Lagu berhasil dihapus!\n");

                // Menampilkan playlist setelah penghapusan
                tampilkanSemuaLagu();

                ditemukan = true;
                break;
            }
        }

        // Menampilkan pesan jika lagu tidak ditemukan
        if (!ditemukan) {
            System.out.println("Lagu yang akan dihapus tidak ditemukan.");
        }
    }

    // Searching (mencari lagu berdasarkan judul menggunakan Linear Search)
    static void cariLagu() {

        boolean ditemukan = false;

        // Meminta pengguna memasukkan judul lagu yang ingin dicari
        System.out.print("Masukkan judul lagu yang ingin dicari: ");
        String judul = input.nextLine();

        // Mencari lagu satu per satu menggunakan Linear Search
        for (int i = 0; i < jumlahLagu; i++) {

            // Membandingkan judul lagu tanpa membedakan huruf besar dan kecil
            if (playlist[i].getJudul().equalsIgnoreCase(judul)) {

                System.out.println("Lagu ditemukan!\n");

                // Menampilkan informasi lagu yang ditemukan
                playlist[i].tampilkanInfo();

                ditemukan = true;
                break;
            }
        }

        // Menampilkan pesan jika lagu tidak ditemukan
        if (!ditemukan) {
            System.out.println("Lagu yang dicari tidak ditemukan.");
        }
    }

    // Bubble Sort (mengurutkan lagu berdasarkan durasi secara ascending)
    static void urutkanLaguBerdasarkanDurasi() {

        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong.");
            return;
        }

        // Menampilkan playlist sebelum sorting
        System.out.println("\n=== Sebelum Sorting ===");
        tampilkanSemuaLagu();

        // Proses Bubble Sort (Ascending)
        for (int i = 0; i < jumlahLagu - 1; i++) {

            for (int j = 0; j < jumlahLagu - i - 1; j++) {

                // Membandingkan durasi dua lagu yang bersebelahan
                if (playlist[j].getDurasi() > playlist[j + 1].getDurasi()) {

                    // Menukar posisi kedua lagu
                    Lagu temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }

        // Menampilkan playlist setelah sorting
        System.out.println("\n=== Setelah Sorting (Ascending) ===");
        tampilkanSemuaLagu();
    }

}