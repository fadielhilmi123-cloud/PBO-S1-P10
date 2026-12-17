package PBOP10;

abstract class Produk {
    private String judul;
    private String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getJudul() {
        return judul;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getPenulis() {
        return penulis;
    }

    abstract String getInfoProduk();
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return "Judul: " + getJudul() +
               "\nPenulis: " + getPenulis() +
               "\nJumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    double waktuMain;

    Games(double waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        return "Judul: " + getJudul() +
               "\nPenulis: " + getPenulis() +
               "\nWaktu Main: " + waktuMain + " jam";
    }
}

public class Soal6 {
    public static void main(String[] args) {
        Komik komik = new Komik(120, "Star Wars: Clone Wars", "George Lucas");
        Games games = new Games(5, "Star Wars Battlefront", "EA Games");

        System.out.println("Data Komik:");
        System.out.println(komik.getInfoProduk());

        System.out.println("\nData Games:");
        System.out.println(games.getInfoProduk());
    }
}
