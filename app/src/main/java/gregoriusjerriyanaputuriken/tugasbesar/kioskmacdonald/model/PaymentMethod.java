package gregoriusjerriyanaputuriken.tugasbesar.kioskmacdonald.model;

public enum PaymentMethod {
    QRIS {
        @Override
        public void simulate() {
            System.out.println(">> [MOCK] Menampilkan QR Code di layar...");
            System.out.println(">> [MOCK] Menunggu pemindaian dari HP Customer... Berhasil!");
        }
    },
    DEBIT_CARD {
        @Override
        public void simulate() {
            System.out.println(">> [MOCK] Silakan masukkan kartu Debit dan PIN...");
            System.out.println(">> [MOCK] Memproses... Transaksi Disetujui!");
        }
    },
    CREDIT_CARD {
        @Override
        public void simulate() {
            System.out.println(">> [MOCK] Silakan tap kartu Kredit Anda...");
            System.out.println(">> [MOCK] Memproses... Transaksi Disetujui!");
        }
    },
    CASH {
        @Override
        public void simulate() {
            System.out.println(">> [MOCK] Mencetak struk pesanan...");
            System.out.println(">> [MOCK] Harap bawa struk ini dan bayar di kasir.");
        }
    };

    // Method abstrak yang wajib diimplementasikan oleh setiap nilai Enum di atas
    public abstract void simulate();
}