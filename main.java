public class Main {
    public static void main(String[] args) {
        Barang aqua = new Barang("BRG001", "Aqua 600ml", 3000, 50);

        System.out.println("=== INPUT DATA BARANG ===");
        System.out.println("ID Barang   : " + aqua.getIdBarang());
        System.out.println("Nama Barang : " + aqua.getNamaBarang());
        System.out.println("Harga       : " + (long) aqua.getHarga());
        System.out.println("Stok        : " + aqua.getStok());
        System.out.println("Data barang berhasil disimpan!");
        System.out.println();

        Transaksi reguler = new PenjualanReguler(aqua, 2);
        reguler.prosesTransaksi();
        System.out.println();

        Transaksi member = new PenjualanMember(aqua, 3, "MBR001");
        member.prosesTransaksi();
    }
} 
