package Task4;

public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator perbandingan dan memahami perilakunya dengan tipe data berbeda.
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        // Latihan 1: Berlatih semua operator perbandingan dengan integers
        // - Buat dua variabel integer: firstNum = 25, secondNum = 18
        int firstNum = 25;
        int secondNum = 18;
        System.out.println("firstNum = " + firstNum + ", secondNum = " + secondNum);

        // - Bandingkan firstNum > secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum > secondNum: " + (firstNum > secondNum));

        // - Bandingkan firstNum < secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum < secondNum: " + (firstNum < secondNum));

        // - Bandingkan firstNum >= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum >= secondNum: " + (firstNum >= secondNum));

        // - Bandingkan firstNum <= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum <= secondNum: " + (firstNum <= secondNum));

        // - Bandingkan firstNum == secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum == secondNum: " + (firstNum == secondNum));

        // - Bandingkan firstNum != secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("firstNum != secondNum: " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        // Latihan 2: Bekerja dengan perbandingan angka floating-point
        // - Buat dua variabel double: price1 = 19.99, price2 = 20.0
        double price1 = 19.99;
        double price2 = 20.0;
        System.out.println("price1 = " + price1 + ", price2 = " + price2);

        // - Bandingkan harga mana yang lebih murah menggunakan operator perbandingan yang sesuai
        System.out.println("price1 < price2 (price1 lebih murah): " + (price1 < price2));

        // - Periksa apakah perbedaan antara harga kurang dari 1.0
        double priceDifference = Math.abs(price2 - price1);
        System.out.println("Perbedaan harga kurang dari 1.0: " + (priceDifference < 1.0));

        // - Buat skenario dimana dua nilai double seharusnya "sama" tetapi tidak karena presisi
        // Contoh: 0.1 + 0.2 dibandingkan dengan 0.3
        double result = 0.1 + 0.2;
        double expected = 0.3;
        System.out.println("0.1 + 0.2 = " + result);
        System.out.println("0.3 = " + expected);
        System.out.println("0.1 + 0.2 == 0.3: " + (result == expected));
        System.out.println("Masalah presisi floating-point!");

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        // Latihan 3: Bandingkan karakter menggunakan operator perbandingan
        // - Buat dua variabel char: letter1 = 'A', letter2 = 'B'
        char letter1 = 'A';
        char letter2 = 'B';
        System.out.println("letter1 = '" + letter1 + "', letter2 = '" + letter2 + "'");

        // - Bandingkan letter1 < letter2 dan jelaskan mengapa hasilnya masuk akal (nilai ASCII)
        System.out.println("letter1 < letter2: " + (letter1 < letter2));
        System.out.println("Nilai ASCII A = " + (int)letter1 + ", B = " + (int)letter2);

        // - Bandingkan huruf kecil dengan huruf besar dan amati hasilnya
        char upperCase = 'A';
        char lowerCase = 'a';
        System.out.println("'" + upperCase + "' < '" + lowerCase + "': " + (upperCase < lowerCase));
        System.out.println("ASCII A = " + (int)upperCase + ", a = " + (int)lowerCase);

        // - Periksa apakah suatu karakter adalah digit dengan membandingkannya dengan '0' dan '9'
        char testChar = '5';
        boolean isDigit = (testChar >= '0' && testChar <= '9');
        System.out.println("'" + testChar + "' adalah digit: " + isDigit);

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        // Latihan 4: Pahami jebakan perbandingan string dan metode yang benar
        // - Buat dua variabel String dengan konten yang sama: name1 = "Java", name2 = "Java"
        String name1 = "Java";
        String name2 = "Java";

        // - Bandingkan name1 == name2 dan print hasilnya
        System.out.println("name1 == name2: " + (name1 == name2));
        System.out.println("(String literal pool - keduanya merujuk objek yang sama)");

        // - Buat string lain: name3 = new String("Java")
        String name3 = new String("Java");

        // - Bandingkan name1 == name3 dan print hasilnya - jelaskan mengapa berbeda dari di atas
        System.out.println("name1 == name3: " + (name1 == name3));
        System.out.println("(name3 adalah objek baru, bukan dari string pool)");

        // - Gunakan metode .equals() untuk membandingkan name1 dan name3 dengan benar
        System.out.println("name1.equals(name3): " + name1.equals(name3));
        System.out.println("(.equals() membandingkan konten, bukan referensi)");

        // - Demonstrasikan perbandingan case-sensitive dengan .equals()
        String name4 = "java";
        System.out.println("name1.equals(\"java\"): " + name1.equals(name4));

        // - Demonstrasikan perbandingan case-insensitive dengan .equalsIgnoreCase()
        System.out.println("name1.equalsIgnoreCase(\"java\"): " + name1.equalsIgnoreCase(name4));

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Gunakan perbandingan dalam skenario dunia nyata
        // - Buat variabel untuk pengecekan nilai siswa
        // grade = 85, passingGrade = 60, honorRoll = 90
        int grade = 85;
        int passingGrade = 60;
        int honorRoll = 90;

        // - Periksa apakah siswa lulus menggunakan operator perbandingan
        boolean isPassing = grade >= passingGrade;
        System.out.println("Siswa lulus (grade >= " + passingGrade + "): " + isPassing);

        // - Periksa apakah siswa memenuhi syarat untuk honor roll
        boolean isHonorRoll = grade >= honorRoll;
        System.out.println("Siswa honor roll (grade >= " + honorRoll + "): " + isHonorRoll);

        // - Buat skenario verifikasi usia
        // age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21
        int age = 17;
        int drivingAge = 16;
        int votingAge = 18;
        int drinkingAge = 21;

        // - Periksa kelayakan untuk mengemudi, memilih, dan minum menggunakan perbandingan
        System.out.println("Boleh mengemudi (age >= " + drivingAge + "): " + (age >= drivingAge));
        System.out.println("Boleh memilih (age >= " + votingAge + "): " + (age >= votingAge));
        System.out.println("Boleh minum (age >= " + drinkingAge + "): " + (age >= drinkingAge));

        // Latihan 6: Skenario shopping dan discount
        // - Buat variabel untuk skenario belanja
        // originalPrice = 100, discountThreshold = 50, customerAge = 65, seniorAge = 60
        double originalPrice = 100;
        double discountThreshold = 50;
        int customerAge = 65;
        int seniorAge = 60;

        // - Periksa apakah pembelian memenuhi syarat untuk diskon bulk (harga > threshold)
        boolean bulkDiscount = originalPrice > discountThreshold;
        System.out.println("Memenuhi syarat diskon bulk: " + bulkDiscount);

        // - Periksa apakah pelanggan memenuhi syarat untuk diskon senior
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Memenuhi syarat diskon senior: " + seniorDiscount);

        // - Gabungkan kondisi untuk menentukan kelayakan akhir
        boolean eligibleForDiscount = bulkDiscount || seniorDiscount;
        System.out.println("Memenuhi syarat untuk diskon: " + eligibleForDiscount);

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        // Latihan 7: Test edge cases dan kondisi batas
        // - Buat variabel 'score' dengan nilai 100
        int score = 100;

        // - Periksa apakah score berada dalam rentang yang valid (0 sampai 100) menggunakan dua operasi perbandingan
        boolean validScore = (score >= 0) && (score <= 100);
        System.out.println("Score " + score + " valid (0-100): " + validScore);

        // - Test nilai batas: apa yang terjadi dengan score = 0, score = 100, score = -1, score = 101
        int[] testScores = {0, 100, -1, 101};
        for (int testScore : testScores) {
            boolean isValid = (testScore >= 0) && (testScore <= 100);
            System.out.println("Score " + testScore + " valid: " + isValid);
        }

        // - Buat pengecekan rentang suhu (rentang valid: -10 sampai 40 derajat Celsius)
        double temperature = 25;
        boolean validTemperature = (temperature >= -10) && (temperature <= 40);
        System.out.println("Suhu " + temperature + "°C valid (-10 to 40): " + validTemperature);

        // Latihan 8: Rantai perbandingan dan kondisi kompleks
        // - Buat variabel: height = 175, minHeight = 160, maxHeight = 200
        int height = 175;
        int minHeight = 160;
        int maxHeight = 200;

        // - Periksa apakah tinggi berada dalam rentang yang dapat diterima menggunakan operator perbandingan
        boolean acceptableHeight = (height >= minHeight) && (height <= maxHeight);
        System.out.println("Tinggi " + height + " dapat diterima (" + minHeight + "-" + maxHeight + "): " + acceptableHeight);

        // - Buat sistem penilaian menggunakan beberapa perbandingan:
        // score >= 90: "A", score >= 80: "B", score >= 70: "C", score >= 60: "D", selainnya: "F"
        int studentScore = 85;
        String letterGrade;

        if (studentScore >= 90) {
            letterGrade = "A";
        } else if (studentScore >= 80) {
            letterGrade = "B";
        } else if (studentScore >= 70) {
            letterGrade = "C";
        } else if (studentScore >= 60) {
            letterGrade = "D";
        } else {
            letterGrade = "F";
        }

        System.out.println("Score " + studentScore + " mendapat grade: " + letterGrade);
    }
}