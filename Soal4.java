package PBOP10;

class Produk {
    protected String judul;
    protected String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul +
               "\nPenulis: " + penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return "Judul: " + judul +
               "\nPenulis: " + penulis +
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
        return "Judul: " + judul +
               "\nPenulis: " + penulis +
               "\nWaktu Main: " + waktuMain + " jam";
    }
}

public class Soal4 {
    public static void main(String[] args) {
        Komik komik = new Komik(120, "Star Wars: Clone Wars", "George Lucas");
        Games games = new Games(5, "Star Wars Battlefront", "EA Games");

        System.out.println("Data Komik:");
        System.out.println(komik.getInfoProduk());

        System.out.println("\nData Games:");
        System.out.println(games.getInfoProduk());
    }
}