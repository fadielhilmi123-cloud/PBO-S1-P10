package PBOP10;

class Bentuk {
    double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang = 10;
    double lebar = 5;

    @Override
    double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    double sisi = 5;

    @Override
    double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    double alas = 10;
    double tinggi = 6;

    @Override
    double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    double jari = 7;

    @Override
    double luas() {
        return 3.14 * jari * jari;
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Bentuk a = new PersegiPanjang();
        Bentuk b = new BujurSangkar();
        Bentuk c = new Segitiga();
        Bentuk d = new Lingkaran();

        System.out.println("Luas Persegi Panjang: " + a.luas());
        System.out.println("Luas Bujur Sangkar: " + b.luas());
        System.out.println("Luas Segitiga: " + c.luas());
        System.out.println("Luas Lingkaran: " + d.luas());
    }
}
