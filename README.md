DeliveryTaxi - Sistem Pengiriman Paket

Sistem program sederhana DeliveryTaxi ini bertujuan untuk mensimulasikan proses pengiriman paket secara digital

Deskripsi Umum
Program DeliveryTaxi merupakan sistem sederhana untuk mensimulasikan proses pengiriman paket antar kota.
Program ini menerapkan konsep Object-Oriented Programming (OOP) seperti inheritance, interface implementation, encapsulation, dan method overriding.
Fitur utamanya meliputi: menampilkan informasi paket, menghitung estimasi waktu, serta melakukan simulasi penundaan dan percepatan pengiriman.

| **No** | **Nama Kelas**     | **Deskripsi Kelas**                                                                                                                                   |
|--------|--------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------|
| 1      | `PackageDetails`   | Menyimpan detail data paket seperti nama barang, kota asal, kota tujuan, biaya kirim, estimasi waktu, dan jarak tempuh.                               |
| 2      | `IPackageDelivery` | Interface yang berisi daftar method wajib yang harus diimplementasikan oleh kelas pengiriman (seperti `checkDeliveryStatus`, `displayRoute`, dll).    |
| 3      | `PackageDelivery`  | Kelas utama yang mengimplementasikan `IPackageDelivery` dan menangani logika simulasi pengiriman (menampilkan info, mempercepat, atau menunda paket). |
| 4      | `MainApp`          | Kelas utama (entry point) yang berisi method `main` untuk menjalankan simulasi pengiriman paket menggunakan objek `PackageDelivery`.                  |

⚙️ Deskripsi Atribut & Method per Kelas
Kelas: PackageDetails
Deskripsi:Menyimpan data terkait paket yang akan dikirim.

| **Atribut**         | **Tipe Data** | **Deskripsi**                     |
| ------------------- | ------------- | --------------------------------- |
| `itemName`          | `String`      | Nama barang yang dikirim          |
| `senderCity`        | `String`      | Kota asal pengirim                |
| `receiverCity`      | `String`      | Kota tujuan penerima              |
| `shippingCost`      | `double`      | Biaya dasar pengiriman            |
| `estTimeDelivery`   | `double`      | Estimasi waktu pengiriman (hari)  |
| `distanceRemaining` | `double`      | Sisa jarak tempuh pengiriman (km) |

Kelas: PackageDelivery

| **Atribut**         | **Tipe Data**        | **Deskripsi**                              |
| ------------------- | -------------------- | ------------------------------------------ |
| `distanceRemaining` | `double`             | Jarak yang masih harus ditempuh oleh paket |
| `PPN_RATE`          | `double` (konstanta) | Tarif pajak (10%)                          |
| `ACCEL_IMPACT_RATE` | `double` (konstanta) | Pengaruh percepatan terhadap waktu tiba    |
| `DELAY_IMPACT_RATE` | `double` (konstanta) | Pengaruh penundaan terhadap waktu tiba     |

| **Method**                                   | **Deskripsi**                                                                                 |
| -------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `checkDeliveryStatus()`                      | Menampilkan status saat ini dari paket (menuju kota penerima)                                 |
| `displayEstimatedTimeOfArrival()`            | Menampilkan estimasi waktu paket akan tiba                                                    |
| `displayRoute()`                             | Menampilkan rute dari kota pengirim ke kota penerima                                          |
| `delayPackage(double distanceIncrease)`      | Menyimulasikan penundaan pengiriman (jarak bertambah dan waktu tiba meningkat)                |
| `acceleratePackage(double distanceDecrease)` | Menyimulasikan percepatan pengiriman (jarak berkurang dan waktu tiba lebih cepat)             |
| `displayBasicInfo()`                         | Menampilkan informasi dasar paket dan biaya akhir (termasuk PPN 10%)                          |
| `detailedInfo()`                             | Menampilkan seluruh informasi detail paket termasuk jarak, estimasi waktu, dan status terkini |

Kelas: MainApp
Deskripsi: Kelas utama yang berfungsi menjalankan seluruh program.

| **Method**            | **Deskripsi**                                                                                                                                                                     |
| --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `main(String[] args)` | Method utama untuk menjalankan simulasi pengiriman. Membuat objek `PackageDelivery`, menampilkan informasi paket, serta menjalankan simulasi penundaan dan percepatan pengiriman. |

