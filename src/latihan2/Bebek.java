package latihan2;

public class Bebek implements Terbang, Berenang {
    private String nama;
    private int kecepatanTerbang;

    public Bebek(String nama, int kecepatanTerbang) {
        this.nama = nama;
        this.kecepatanTerbang = kecepatanTerbang;
    }

    @Override
    public void lepasLandas() {
        System.out.println(nama + " sedang lepas landas...");
    }

    @Override
    public void terbang() {
        System.out.println(nama + " terbang di udara dengan kecepatan " + kecepatanTerbang + " km/jam");
    }

    @Override
    public void mendarat() {
        System.out.println(nama + " mendarat dengan mulus");
    }

    @Override
    public void berenang() {
        System.out.println(nama + " sedang berenang di permukaan air");
    }

    @Override
    public void menyelam() {
        System.out.println(nama + " menyelam dengan kedalaman 2 meter");
    }
}
