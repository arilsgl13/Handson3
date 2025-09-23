package Task3;

public class AugmentedAssignmentsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Augmented Assignments
         *
         * Instruksi: Lengkapi semua tugas latihan di bawah ini untuk berlatih
         * operator augmented assignment dan memahami efisiensinya.
         */

        // ===== AUGMENTED ASSIGNMENTS DASAR =====
        System.out.println("=== AUGMENTED ASSIGNMENTS DASAR ===");

        // Latihan 1: Berlatih semua operator augmented assignment
        // - Deklarasikan variabel 'score' dengan nilai awal 100
        int score = 100;
        System.out.println("Score awal: " + score);

        // - Gunakan += untuk menambah 25 ke score, lalu print hasilnya
        score += 25; // score = score + 25
        System.out.println("Setelah += 25: " + score);

        // - Gunakan -= untuk mengurangi 15 dari score, lalu print hasilnya
        score -= 15; // score = score - 15
        System.out.println("Setelah -= 15: " + score);

        // - Gunakan *= untuk mengalikan score dengan 2, lalu print hasilnya
        score *= 2; // score = score * 2
        System.out.println("Setelah *= 2: " + score);

        // - Gunakan /= untuk membagi score dengan 4, lalu print hasilnya
        score /= 4; // score = score / 4
        System.out.println("Setelah /= 4: " + score);

        // - Gunakan %= untuk mendapat sisa bagi ketika score dibagi 10, lalu print hasilnya
        score %= 10; // score = score % 10
        System.out.println("Setelah %= 10: " + score);

        // ===== PERBANDINGAN DENGAN REGULAR ASSIGNMENTS =====
        System.out.println("\n=== PERBANDINGAN: AUGMENTED vs REGULAR ===");

        // Latihan 2: Bandingkan augmented assignments dengan regular assignments
        // - Buat dua variabel identik 'value1' dan 'value2' dengan nilai 50
        int value1 = 50;
        int value2 = 50;

        // - Untuk value1, gunakan regular assignment: value1 = value1 + 30
        value1 = value1 + 30;
        // - Untuk value2, gunakan augmented assignment: value2 += 30
        value2 += 30;
        // - Print kedua nilai untuk memastikan keduanya sama
        System.out.println("Regular assignment (value1 = value1 + 30): " + value1);
        System.out.println("Augmented assignment (value2 += 30): " + value2);

        // - Reset kedua nilai ke 80
        value1 = 80;
        value2 = 80;
        // - Untuk value1, gunakan regular assignment: value1 = value1 * 3
        value1 = value1 * 3;
        // - Untuk value2, gunakan augmented assignment: value2 *= 3
        value2 *= 3;
        // - Print kedua nilai untuk memastikan keduanya sama
        System.out.println("Regular assignment (value1 = value1 * 3): " + value1);
        System.out.println("Augmented assignment (value2 *= 3): " + value2);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 3: Gunakan augmented assignments dalam skenario praktis
        // - Buat variabel 'bankBalance' dengan nilai awal 1000
        double bankBalance = 1000;
        System.out.println("Saldo awal: " + bankBalance);

        // - Simulasikan deposit: tambahkan 250 ke bankBalance menggunakan +=
        bankBalance += 250;
        System.out.println("Setelah deposit 250: " + bankBalance);

        // - Simulasikan penarikan: kurangi 75 dari bankBalance menggunakan -=
        bankBalance -= 75;
        System.out.println("Setelah penarikan 75: " + bankBalance);

        // - Simulasikan kalkulasi bunga: kalikan bankBalance dengan 1.05 (bunga 5%) menggunakan *=
        bankBalance *= 1.05;
        System.out.println("Setelah bunga 5%: " + bankBalance);

        // - Print saldo akhir
        System.out.println("Saldo akhir: " + bankBalance);

        // Latihan 4: Pola counter dan accumulator
        // - Buat variabel 'totalSales' dimulai dari 0
        int totalSales = 0;

        // - Tambahkan jumlah penjualan harian menggunakan += : hari1 = 150, hari2 = 200, hari3 = 175
        totalSales += 150; // hari 1
        System.out.println("Total sales setelah hari 1: " + totalSales);
        totalSales += 200; // hari 2
        System.out.println("Total sales setelah hari 2: " + totalSales);
        totalSales += 175; // hari 3
        System.out.println("Total sales setelah hari 3: " + totalSales);

        // - Buat variabel 'productionCount' dimulai dari 1000
        int productionCount = 1000;
        System.out.println("Production count awal: " + productionCount);

        // - Simulasikan barang cacat yang dihapus: kurangi 25 menggunakan -=
        productionCount -= 25;
        System.out.println("Setelah menghapus barang cacat: " + productionCount);

        // - Simulasikan bonus produksi: kalikan dengan 1.1 menggunakan *=
        productionCount *= 1.1;
        System.out.println("Setelah bonus produksi: " + productionCount);

        // - Print kedua totalSales dan productionCount akhir
        System.out.println("Total Sales akhir: " + totalSales);
        System.out.println("Production Count akhir: " + productionCount);

        // ===== BEKERJA DENGAN TIPE DATA BERBEDA =====
        System.out.println("\n=== TIPE DATA BERBEDA ===");

        // Latihan 5: Berlatih augmented assignments dengan berbagai tipe data
        // - Buat variabel double 'temperature' dengan nilai 20.5
        double temperature = 20.5;
        System.out.println("Suhu awal (Celsius): " + temperature);

        // - Gunakan += untuk menambah 5.7 ke temperature
        temperature += 5.7;
        System.out.println("Setelah += 5.7: " + temperature);

        // - Gunakan *= untuk mengalikan temperature dengan 1.8 (bagian dari konversi Celsius ke Fahrenheit)
        temperature *= 1.8;
        System.out.println("Setelah *= 1.8: " + temperature);

        // - Gunakan += untuk menambah 32 (melengkapi konversi Celsius ke Fahrenheit)
        temperature += 32;
        System.out.println("Setelah += 32: " + temperature);

        // - Print suhu akhir dalam Fahrenheit
        System.out.println("Suhu akhir (Fahrenheit): " + temperature);

        // Latihan 6: Penggabungan string dengan +=
        // - Buat variabel String 'message' dengan nilai "Hello"
        String message = "Hello";
        System.out.println("Message awal: " + message);

        // - Gunakan += untuk menambah " World" ke message
        message += " World";
        System.out.println("Setelah += \" World\": " + message);

        // - Gunakan += untuk menambah "!" ke message
        message += "!";
        System.out.println("Setelah += \"!\": " + message);

        // - Print pesan akhir
        System.out.println("Pesan akhir: " + message);

        // Latihan 7: Tantangan - Hitung nilai majemuk
        // - Buat variabel 'investment' dengan nilai 5000
        double investment = 5000;
        System.out.println("Investasi awal: " + investment);

        // - Terapkan pertumbuhan majemuk 3 tahun pada 7% per tahun menggunakan *=
        // (Lakukan ini tiga kali: investment *= 1.07)
        investment *= 1.07; // tahun 1
        System.out.println("Setelah tahun 1 (7%): " + investment);
        investment *= 1.07; // tahun 2
        System.out.println("Setelah tahun 2 (7%): " + investment);
        investment *= 1.07; // tahun 3
        System.out.println("Setelah tahun 3 (7%): " + investment);

        // - Print nilai investasi akhir
        System.out.println("Nilai investasi akhir: " + investment);

        // - Hitung berapa profit yang didapat (nilai akhir - 5000 awal)
        double profit = investment - 5000;
        System.out.println("Profit yang didapat: " + profit);
    }
}
