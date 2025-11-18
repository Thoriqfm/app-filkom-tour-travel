package entity;

public class Karyawan {

    private String nama;
    private String alamat;
    private String noTelp;
    private String jenisKelamin;
    private String jabatan;

    // Constructor
    public Karyawan(String nama, String alamat, String noTelp, String jenisKelamin, String jabatan) {
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.jenisKelamin = jenisKelamin;
        this.jabatan = jabatan;
    }

    // Getter and Setter
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoTelp() {
        return noTelp;
    }

    public void setNoTelp(String noTelp) {
        this.noTelp = noTelp;
    }

    public String getJenisKelamin() {
        return jenisKelamin;
    }

    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    // display for Info (Karyawan)
    public void displayInfoKaryawan() {
        System.out.println("INFORMASI KARYAWAN");
        System.out.println("Nama : " + String.format(nama));
        System.out.println("Alamat : " + String.format(alamat));
        System.out.println("No. Telp : " + String.format(noTelp));
        System.out.println("Jenis Kelamin : " + String.format(jenisKelamin));
        System.out.println("Jabatan : " + String.format(jabatan));
    }
}
