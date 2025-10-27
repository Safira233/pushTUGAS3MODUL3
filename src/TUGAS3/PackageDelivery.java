package TUGAS3;

public abstract class PackageDelivery {
    protected String senderCity;   //  (Kota Pengirim)
    protected String receiverCity; //  (Kota Penerima/Tujuan)
    protected double shippingCost; //  (Biaya Kirim)
    protected double estTimeDelivery; // (Estimasi Waktu Tiba dalam jam/hari)
    // Properti (Variabel) -
    private String itemName;     // pName (Nama Barang/Paket)

    // Method untuk Menampilkan Info Dasar Paket
    public abstract void displayBasicInfo();

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getSenderCity() {
        return senderCity;
    }

    public String getReceiverCity() {
        return receiverCity;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    public double getEstTimeDelivery() {
        return estTimeDelivery;
    }
}
