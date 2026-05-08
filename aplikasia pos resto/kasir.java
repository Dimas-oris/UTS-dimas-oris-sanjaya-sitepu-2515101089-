class kasir extends user {
    private String username;
    private String password;

    public kasir(int id, String name, String username, String password) {
        super(id, name);
        this.username = username;
        this.password = password;   
    }
    @Override
    public void login() {
        System.out.println("Kasir " + name + " berhasil login dengan username: " + username);
    }
    public void prosesTransaksi() {
        System.out.println("Kasir " + name + " sedang memproses transaksi.");
    }

    
}
