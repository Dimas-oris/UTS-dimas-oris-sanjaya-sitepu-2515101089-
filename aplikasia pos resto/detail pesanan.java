class detail pesanan {
    private menu menu;
    private int jumlah;
    private double totalHarga;
    
    public detail pesanan(menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
        hitungSubtotal();
}
public void hitungSubtotal() {
    subtotalHarga = menu.getHarga() * jumlah; 
}
public double getSubtotal() {
    return subtotalHarga;
}
public void tampilDetailPesanan() {
    System.out.println("Menu: " + menu.getNamaMenu());
    System.out.println("Jumlah: " + jumlah);
    System.out.println("Subtotal Harga: " + subtotalHarga);
}
}


