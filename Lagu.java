// Class Lagu digunakan untuk merepresentasikan satu objek lagu
// Setiap objek lagu memiliki judul, nama artis, dan durasi lagu
class Lagu {

    // Atribut judul digunakan untuk menyimpan judul lagu
    private String judul;

    // Atribut artis digunakan untuk menyimpan nama penyanyi atau pembuat lagu
    private String artis;

    // Atribut durasi digunakan untuk menyimpan lama lagu dalam satuan menit
    private double durasi;

    // Constructor digunakan untuk mengisi nilai awal objek Lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter judul digunakan untuk mengambil nilai judul lagu
    public String getJudul() {
        return judul;
    }

    // Setter judul digunakan untuk mengubah nilai judul lagu
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Getter artis digunakan untuk mengambil nilai nama artis
    public String getArtis() {
        return artis;
    }

    // Setter artis digunakan untuk mengubah nilai nama artis
    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Getter durasi digunakan untuk mengambil nilai durasi lagu
    public double getDurasi() {
        return durasi;
    }

    // Setter durasi digunakan untuk mengubah nilai durasi lagu
    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }

    // Method tampilkanInfo digunakan untuk menampilkan informasi lagu
    public void tampilkanInfo() {
        System.out.println(judul + " - " + artis + " (" + durasi + " menit)");
    }
}