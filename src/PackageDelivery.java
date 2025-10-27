import TUGAS3.PackageDetails;

public class PackageDelivery extends TUGAS3.PackageDelivery implements IPackageDelivery, PackageDeliveryContract {
    public static final double PPN_RATE = 0.1;
    public static final double ACCEL_IMPACT_RATE = 0.01;
    public static final double DELAY_IMPACT_RATE = 0.05;

    private double distanceRemaining; // speed (Sisa Jarak dalam km)

    // Konstanta (Batas Maksimum dan Minimum)
    private static final double MIN_DISTANCE = 5;
    private static final double MAX_DISTANCE = 1000;

    // Constructor -
    public PackageDelivery(PackageDetails packageDetails) {

        this.setItemName(packageDetails.itemName());
        this.setSenderCity(packageDetails.senderCity());
        this.setReceiverCity(packageDetails.receiverCity());
        this.setShippingCost(packageDetails.shippingCost());
        this.setEstTimeDelivery(packageDetails.estTimeDelivery());
        this.setDistanceRemaining(packageDetails.distanceRemaining());
    }

    // Method untuk Cek Status Pengiriman
    @Override
    public void checkDeliveryStatus() {
        System.out.println("Status paket: Paket menuju ke " + getReceiverCity());
    }

    // Method untuk Menampilkan Estimasi Waktu Tiba
    @Override
    public void displayEstimatedTimeOfArrival() {
        System.out.println("Estimasi waktu tiba: " + getEstTimeDelivery() + " hari");
    }

    // Method untuk Menampilkan Rute Pengiriman
    @Override
    public void displayRoute() {
        System.out.println("Rute Pengiriman: " + getSenderCity() + " --> " + getReceiverCity());
    }

    // Method untuk Mensimulasikan Penundaan (Jarak bertambah / Pengiriman melambat)
    @Override
    public void delayPackage(double distanceIncrease) { // speedReduction
        setDistanceRemaining(getDistanceRemaining() + distanceIncrease); // speed -= speedReduction

        // Cek Batas Minimum (di sini kita cek jika jarak menjadi terlalu dekat)
        if (getDistanceRemaining() < MIN_DISTANCE) {
            setDistanceRemaining(MIN_DISTANCE);
        }

        // Simulasikan waktu tiba bertambah karena penundaan
        setEstTimeDelivery(getEstTimeDelivery() + distanceIncrease * DELAY_IMPACT_RATE); // duration += speedReduction * 0.5 (Logika serupa)

        System.out.println("Paket tertunda! Sisa Jarak saat ini: " + getDistanceRemaining() + " km");
    }

    // Method untuk Mempercepat Pengiriman (Jarak berkurang / Pengiriman dipercepat)
    @Override
    public void acceleratePackage(double distanceDecrease) { // speedIncrease
        setDistanceRemaining(getDistanceRemaining() - distanceDecrease); // speed += speedIncrease

        // Cek Batas Maksimum (di sini kita cek jika jarak menjadi terlalu jauh / belum terkirim)
        if (getDistanceRemaining() > MAX_DISTANCE) {
            setDistanceRemaining(MAX_DISTANCE);
        }

        // Simulasikan waktu tiba berkurang
        setEstTimeDelivery(getEstTimeDelivery() - distanceDecrease * ACCEL_IMPACT_RATE); // Logika serupa

        System.out.println("Pengiriman dipercepat! Sisa Jarak saat ini: " + getDistanceRemaining() + " km");
    }

    // Method untuk Menampilkan Info Dasar Paket -
    @Override
    public void displayBasicInfo() {
        pilihan();
    }

    private void pilihan() {
        System.out.println("Nama Barang    : " + getItemName());
        System.out.println("Kota Pengirim  : " + getSenderCity());
        System.out.println("Kota Penerima  : " + getReceiverCity());
        System.out.println("Biaya Dasar    : " + getShippingCost());
        double totalShippingFee	 = getShippingCost() + (getShippingCost() * PPN_RATE);
        System.out.println("Biaya Akhir    : " + totalShippingFee	 + " (Termasuk 10% PPN)");
    }

    // Method untuk Menampilkan Info Lengkap -
    @Override
    public void detailedInfo() {
        displayBasicInfo(); // Panggil displayBasicInfo()
        System.out.println("Estimasi Tiba  : " + getEstTimeDelivery() + " hari"); // duration
        System.out.println("Sisa Jarak     : " + getDistanceRemaining() + " km"); // speed
    }

    @Override
    public void setSenderCity(String senderCity) {
        this.senderCity = senderCity;
    }

    @Override
    public void setReceiverCity(String receiverCity) {
        this.receiverCity = receiverCity;
    }

    @Override
    public void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
    }

    @Override
    public void setEstTimeDelivery(double estTimeDelivery) {
        this.estTimeDelivery = estTimeDelivery;
    }

    @Override
    public double getDistanceRemaining() {
        return distanceRemaining;
    }

    @Override
    public void setDistanceRemaining(double distanceRemaining) {
        this.distanceRemaining = distanceRemaining;
    }
}