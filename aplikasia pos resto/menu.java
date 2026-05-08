class menu {
    private int idmenu;
    private String namaMenu;
    private double harga;
    private int stok;

    public menu(int idmenu, String namaMenu, double harga, int stok) {
        this.idmenu = idmenu;
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.stok = stok;
    }
    public int getIdmenu() {
        return idmenu;
    }
    public double getHarga() {
        return harga;
    }
    public int getStok() {
        return stok;
    }
    public void setStok(int stok) {
        this.stok = stok;
    }
    public void tampilMenu() {
        System.out.println("ID Menu: " + idmenu);
        System.out.println("Nama Menu: " + namaMenu);
        System.out.println("Harga: " + harga);
        System.out.println("Stok: " + stok);
    }

    
}
