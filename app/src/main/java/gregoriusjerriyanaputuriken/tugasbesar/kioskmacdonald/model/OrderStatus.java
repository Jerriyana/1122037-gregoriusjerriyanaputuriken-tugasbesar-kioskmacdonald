package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

public enum OrderStatus {
    PENDING,  // Saat pesanan masih di keranjang (belum bayar)
    PAID,     // Setelah mock payment berhasil
    FINISHED  // Setelah admin menyelesaikan pesanan di dapur
}
