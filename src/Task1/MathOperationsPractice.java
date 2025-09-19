package Task1;

public class MathOperationsPractice {
    public static void main(String[] args) {

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        int num1 = 25;
        int num2 = 4;

        int penjumlahan = num1 + num2;
        int pengurangan = num1 - num2;
        int perkalian = num1 * num2;
        int pembagian = num1 / num2;  // pembagian integer
        int modulus = num1 % num2;    // sisa bagi

        System.out.println("num1 = " + num1 + ", num2 = " + num2);
        System.out.println("Penjumlahan: " + num1 + " + " + num2 + " = " + penjumlahan);
        System.out.println("Pengurangan: " + num1 + " - " + num2 + " = " + pengurangan);
        System.out.println("Perkalian: " + num1 + " * " + num2 + " = " + perkalian);
        System.out.println("Pembagian: " + num1 + " / " + num2 + " = " + pembagian);
        System.out.println("Modulus: " + num1 + " % " + num2 + " = " + modulus);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2: Jelajahi berbagai jenis pembagian
        int pembagianInteger = 17 / 5;
        double pembagianFloating = 17.0 / 5;
        double pembagianCasting = (double)17 / 5;

        System.out.println("Pembagian integer: 17 / 5 = " + pembagianInteger);
        System.out.println("Pembagian floating-point: 17.0 / 5 = " + pembagianFloating);
        System.out.println("Pembagian dengan casting: (double)17 / 5 = " + pembagianCasting);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        double panjang = 12.5;
        double lebar = 8.3;
        double luasPersegiPanjang = panjang * lebar;
        double kelilingPersegiPanjang = 2 * (panjang + lebar);

        System.out.println("Luas persegi panjang (12.5 x 8.3): " + String.format("%.2f", luasPersegiPanjang) + " unit²");
        System.out.println("Keliling persegi panjang: " + String.format("%.2f", kelilingPersegiPanjang) + " unit");

        // Hitung total harga dengan pajak
        int jumlahBarang = 3;
        double hargaPerBarang = 15.99;
        double pajak = 0.08; // 8%
        double totalSebelumPajak = jumlahBarang * hargaPerBarang;
        double totalPajak = totalSebelumPajak * pajak;
        double totalSetelahPajak = totalSebelumPajak + totalPajak;

        System.out.println("Total harga 3 barang (@$15.99) dengan pajak 8%:");
        System.out.println("  Subtotal: $" + String.format("%.2f", totalSebelumPajak));
        System.out.println("  Pajak: $" + String.format("%.2f", totalPajak));
        System.out.println("  Total: $" + String.format("%.2f", totalSetelahPajak));

        // Konversi suhu Celsius ke Fahrenheit
        double celsius = 25;
        double fahrenheit = (celsius * 9.0/5) + 32;

        System.out.println("Konversi suhu: " + celsius + "°C = " + String.format("%.1f", fahrenheit) + "°F");

        // Hitung minggu penuh dan hari sisa dari 50 hari
        int totalHari = 50;
        int mingguPenuh = totalHari / 7;
        int hariSisa = totalHari % 7;

        System.out.println("50 hari = " + mingguPenuh + " minggu penuh + " + hariSisa + " hari sisa");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks

        // Hitung jarak
        double kecepatan = 65.5; // km/jam
        double waktu = 2.75;     // jam
        double jarak = kecepatan * waktu;

        System.out.println("Jarak tempuh: " + kecepatan + " km/jam × " + waktu + " jam = " +
                String.format("%.2f", jarak) + " km");

        // Hitung bunga majemuk
        double pokok = 1000;
        double sukuBunga = 0.05; // 5%
        int waktuTahun = 3;
        double jumlahAkhir = pokok * Math.pow(1 + sukuBunga, waktuTahun);

        System.out.println("Bunga majemuk:");
        System.out.println("  Pokok: $" + String.format("%.2f", pokok));
        System.out.println("  Suku bunga: " + (sukuBunga * 100) + "%");
        System.out.println("  Waktu: " + waktuTahun + " tahun");
        System.out.println("  Jumlah akhir: $" + String.format("%.2f", jumlahAkhir));

        // Hitung rata-rata dari lima nilai ujian
        int nilai1 = 85, nilai2 = 92, nilai3 = 78, nilai4 = 96, nilai5 = 88;
        double rataRata = (nilai1 + nilai2 + nilai3 + nilai4 + nilai5) / 5.0;

        System.out.println("Rata-rata nilai ujian (" + nilai1 + ", " + nilai2 + ", " +
                nilai3 + ", " + nilai4 + ", " + nilai5 + "): " +
                String.format("%.2f", rataRata));
    }
}