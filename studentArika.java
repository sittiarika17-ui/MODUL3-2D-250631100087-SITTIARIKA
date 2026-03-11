// Class Mahasiswa
class Mahasiswa {

    // Modifier private (atribut tidak bisa diakses langsung dari luar class)
    private String nama;
    private int umur;

    // Constructor
    public Mahasiswa(String nama, int umur) {
        // this digunakan untuk membedakan variabel atribut dan parameter
        this.nama = nama;
        this.umur = umur;
    }

    // Method dengan modifier public
    public void tampilkanData() {
        System.out.println("Nama Mahasiswa : " + nama);
        System.out.println("Umur Mahasiswa : " + umur);
    }
}

// Class utama
public class Main {
    public static void main(String[] args) {

        // Membuat objek menggunakan constructor
        Mahasiswa mhs1 = new Mahasiswa("Sitti Arika", 17);

        // Memanggil method
        mhs1.tampilkanData();
    }
}
