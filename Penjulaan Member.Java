public class PenjualanMember implements Transaksi {
    private static final double DISKON_MEMBER = 0.10;

    private Barang barang;
    private int jumlah;
    private String kodeMember;

    public PenjualanMember(Barang barang, int jumlah, String kodeMember) {
        this.barang = barang;
        this.jumlah = jumlah;
        this.kodeMember = kodeMember;
    }

    @Override
    public void prosesTransaksi() {
        System.out.println("=== PENJUALAN MEMBER ===");
        barang.kurangiStok(jumlah);
        double total = barang.getHarga() * jumlah;
        double diskon = total * DISKON_MEMBER;
        double totalBayar = total - diskon;
        System.out.println("Kode Member  : " + kodeMember);
        System.out.println("Item         : " + barang.getNamaBarang() + " x " + jumlah);
        System.out.println("Total Belanja: Rp " + (long) total);
        System.out.println("Diskon Member: Rp " + (long) diskon);
        System.out.println("Total Bayar  : Rp " + (long) totalBayar);
        System.out.println("Sisa Stok    : " + barang.getStok());
    }
}
