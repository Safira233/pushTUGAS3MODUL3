public interface IPackageDelivery {
    // Method untuk Cek Status Pengiriman -
    void checkDeliveryStatus();

    // Method untuk Menampilkan Estimasi Waktu Tiba
    void displayEstimatedTimeOfArrival();

    // Method untuk Menampilkan Rute Pengiriman
    void displayRoute();

    // Method untuk Mensimulasikan Penundaan (Jarak bertambah / Pengiriman melambat)
    void delayPackage(double distanceIncrease);

    // Method untuk Mempercepat Pengiriman (Jarak berkurang / Pengiriman dipercepat) -
    void acceleratePackage(double distanceDecrease);

    // Method untuk Menampilkan Info Dasar Paket -
    void displayBasicInfo();

    // Method untuk Menampilkan Info Lengkap -
    void detailedInfo();

    String getItemName();

    void setItemName(String itemName);

    String getSenderCity();

    void setSenderCity(String senderCity);

    String getReceiverCity();

    void setReceiverCity(String receiverCity);

    double getShippingCost();

    void setShippingCost(double shippingCost);

    double getEstTimeDelivery();

    void setEstTimeDelivery(double estTimeDelivery);

    double getDistanceRemaining();

    void setDistanceRemaining(double distanceRemaining);
}
