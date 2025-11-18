package entity;

public class Mobil {

    private String noPlat;
    private String merkMobil;
    private String warnaMobil;
    private String tahunKeluaran;

    // Constructor
    public Mobil(String noPlat, String merkMobil, String warnaMobil, String tahunKeluaran) {
        this.noPlat = noPlat;
        this.merkMobil = merkMobil;
        this.warnaMobil = warnaMobil;
        this.tahunKeluaran = tahunKeluaran;
    }

    // Getter and Setter
    public String getNoPlat() {
        return noPlat;
    }

    public void setNoPlat(String noPlat) {
        this.noPlat = noPlat;
    }

    public String getMerkMobil() {
        return merkMobil;
    }

    public void setMerkMobil(String merkMobil) {
        this.merkMobil = merkMobil;
    }

    public String getWarnaMobil() {
        return warnaMobil;
    }

    public void setWarnaMobil(String warnaMobil) {
        this.warnaMobil = warnaMobil;
    }

    public String getTahunKeluaran() {
        return tahunKeluaran;
    }

    public void setTahunKeluaran(String tahunKeluaran) {
        this.tahunKeluaran = tahunKeluaran;
    }

    // display for Info (Mobil)
    public void displayInfoMobil() {
        System.out.println("INFORMASI MOBIL");
        System.out.println("No. Plat : " + String.format(noPlat));
        System.out.println("Merek Mobil : " + String.format(merkMobil));
        System.out.println("Tahun Keluaran : " + String.format(tahunKeluaran));
    }
}
