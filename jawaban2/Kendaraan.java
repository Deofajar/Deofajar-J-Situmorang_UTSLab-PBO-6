package jawaban2;

public class Kendaraan {
    private String jenis; // Mobil, Motor, atau Truk [cite: 116]
    private int durasi;   // Dalam jam [cite: 117]

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    public void hitungBiaya(int durasiManual) {
        this.durasi = durasiManual;
    }

    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
    }

    public double getTotalBiaya() {
        double biayaPerJam;

        if (jenis.equalsIgnoreCase("Motor")) {
            biayaPerJam = 2000;
        } else if (jenis.equalsIgnoreCase("Mobil")) {
            biayaPerJam = 5000;
        } else { // Truk
            biayaPerJam = 10000;
        }

        double total = biayaPerJam * durasi;

        // Diskon 10% jika parkir lebih dari 5 jam
        if (durasi > 5) {
            total = total * 0.9;
        }
        return total;
    }

    public String getJenis() { return jenis; }
    public int getDurasi() { return durasi; }
}