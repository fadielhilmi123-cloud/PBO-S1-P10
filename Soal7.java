package PBOP10;

class Kendaraan {
    String model;

    Kendaraan(String model) {
        this.model = model;
    }

    void informasi() {
        System.out.println("Model: " + model);
    }
}

class Mobil extends Kendaraan {
    String nama;
    String jenis;

    Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("Kendaraan Mobil");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class Pesawat extends Kendaraan {
    String nama;
    String jenis;

    Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("Kendaraan Pesawat");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class KapalLaut extends Kendaraan {
    String nama;
    String jenis;

    KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("Kendaraan Kapal Laut");
        System.out.println("Model: " + model);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

public class Soal7 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("SUV", "Toyota Fortuner", "Darat");
        Pesawat pesawat = new Pesawat("Komersial", "Boeing 737", "Udara");
        KapalLaut kapal = new KapalLaut("Penumpang", "Kapal Ferry", "Laut");

        mobil.informasi();

        System.out.println();

        pesawat.informasi();

        System.out.println();

        kapal.informasi();
    }
}
