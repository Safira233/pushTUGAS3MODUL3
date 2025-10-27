import TUGAS3.PackageDetails;

/**
 * Kelas MainApp merupakan kelas utama yang menjalankan simulasi sistem pengiriman paket.
 * Program ini menggunakan implementasi dari antarmuka {@code IPackageDelivery}
 * untuk menampilkan informasi detail paket, status pengiriman, serta simulasi penundaan
 * dan percepatan proses pengiriman.
 *
 * <p>
 * Fitur yang ditampilkan meliputi:
 * <ul>
 *     <li>Menampilkan detail paket (nama, asal, tujuan, berat, biaya, dan jarak)</li>
 *     <li>Menampilkan status pengiriman</li>
 *     <li>Menampilkan rute dan estimasi waktu tiba</li>
 *     <li>Simulasi kondisi pengiriman seperti penundaan dan percepatan</li>
 * </ul>
 *
 * <p>
 * Program ini merupakan contoh penerapan konsep OOP pada Java yang melibatkan:
 * <ul>
 *     <li>Interface (IPackageDelivery)</li>
 *     <li>Class konkret (PackageDelivery)</li>
 *     <li>Class data (PackageDetails)</li>
 * </ul>
 *
 * @author (Nama Kamu)
 * @version 1.0
 */
public class MainApp {

    /**
     * Method utama yang menjadi titik awal eksekusi program.
     * Di dalam method ini, dibuat sebuah objek pengiriman paket dengan detail tertentu.
     * Kemudian dilakukan pemanggilan method-method dari interface
     * {@code IPackageDelivery} untuk menampilkan dan mensimulasikan proses pengiriman.
     *
     * @param args argumen baris perintah (tidak digunakan dalam program ini)
     */
    public static void main(String[] args) {
        // Membuat objek PackageDelivery dengan detail paket tertentu
        IPackageDelivery paket = new PackageDelivery(
                new PackageDetails("Laptop", "Bandung", "Surabaya", 50000.0, 3.0, 700.0));

        // Menampilkan informasi lengkap paket
        paket.detailedInfo();

        // Mengecek status pengiriman
        paket.checkDeliveryStatus();

        // Menampilkan rute dan estimasi waktu tiba
        paket.displayRoute();
        paket.displayEstimatedTimeOfArrival();

        // Simulasi kondisi pengiriman
        System.out.println("\n--- Simulasi Status ---\n");

        // Menyimulasikan kondisi paket tertunda (misalnya karena kendala cuaca)
        paket.delayPackage(50);

        // Menyimulasikan kondisi paket dipercepat (misalnya karena jalur khusus)
        paket.acceleratePackage(25);
    }
}
