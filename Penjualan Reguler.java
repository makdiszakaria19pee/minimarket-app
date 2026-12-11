public class PenjualanReguler implements Transaksi {
    private Barang barang;
    private int jumlah;

    public PenjualanReguler(Barang barang, int jumlah) {
        this.barang = barang;
        this.jumlah = jumlah;
    }

    @Override
    public void prosesTransaksi() {
        System.out.println("=== PENJUALAN REGULER ===");
        barang.kurangiStok(jumlah);
        double total = barang.getHarga() * jumlah;
        System.out.println("Item        : " + barang.getNamaBarang() + " x " + jumlah);
        System.out.println("Total Bayar : Rp " + (long) total);
        System.out.println("Sisa Stok   : " + barang.getStok());
    }
}
