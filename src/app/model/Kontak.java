package app.model;

public class Kontak {
    private String nama;
    private String telepon;
    private String email;
    private String alamat;

    public Kontak(String nama, String telepon, String email, String alamat) {
        this.nama = nama;
        this.telepon = telepon;
        this.email = email;
        this.alamat = alamat;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getTelepon() { return telepon; }
    public void setTelepon(String telepon) { this.telepon = telepon; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
}
