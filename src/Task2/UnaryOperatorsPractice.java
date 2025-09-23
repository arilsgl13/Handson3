package Task2;

public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1: Increment dan decrement dasar
        // - Buat variabel 'counter' dengan nilai 5
        int counter = 5;
        System.out.println("Counter awal: " + counter);

        // - Gunakan pre-increment (++counter) dan print hasilnya
        System.out.println("Pre-increment (++counter): " + (++counter)); // counter = 6

        // - Gunakan post-increment (counter++) dan print hasilnya
        System.out.println("Post-increment (counter++): " + (counter++)); // print 6, counter = 7
        System.out.println("Counter setelah post-increment: " + counter);

        // - Reset counter ke 5, lalu gunakan pre-decrement (--counter) dan print hasilnya
        counter = 5;
        System.out.println("Pre-decrement (--counter): " + (--counter)); // counter = 4

        // - Gunakan post-decrement (counter--) dan print hasilnya
        System.out.println("Post-decrement (counter--): " + (counter--)); // print 4, counter = 3
        System.out.println("Counter setelah post-decrement: " + counter);

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        // Latihan 2: Pahami perbedaan antara pre dan post increment
        // - Buat dua variabel: a = 10, b = 10
        int a = 10;
        int b = 10;

        // - Buat variabel 'result1' dan assign nilai dari ++a (pre-increment)
        int result1 = ++a; // a di-increment dulu menjadi 11, lalu assign ke result1
        // - Print kedua 'a' dan 'result1' - amati nilainya
        System.out.println("Pre-increment: a = " + a + ", result1 = " + result1);

        // - Buat variabel 'result2' dan assign nilai dari b++ (post-increment)
        int result2 = b++; // b di-assign ke result2 dulu (10), baru kemudian b di-increment menjadi 11
        // - Print kedua 'b' dan 'result2' - amati nilainya
        System.out.println("Post-increment: b = " + b + ", result2 = " + result2);

        // - Jelaskan dalam komentar apa yang Anda amati tentang perbedaannya
        /*
         * PENGAMATAN:
         * Pre-increment (++a): Variabel di-increment DULU, baru nilainya digunakan
         * Post-increment (b++): Nilai variabel digunakan DULU, baru di-increment
         * Hasil: result1 = 11 (nilai a setelah increment), result2 = 10 (nilai b sebelum increment)
         */

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        // Latihan 3: Pahami perbedaan antara pre dan post decrement
        // - Buat dua variabel: x = 8, y = 8
        int x = 8;
        int y = 8;

        // - Print nilai dari --x (pre-decrement) dan kemudian print x lagi
        System.out.println("Pre-decrement (--x): " + (--x)); // x = 7
        System.out.println("Nilai x setelah pre-decrement: " + x);

        // - Print nilai dari y-- (post-decrement) dan kemudian print y lagi
        System.out.println("Post-decrement (y--): " + (y--)); // print 8, y = 7
        System.out.println("Nilai y setelah post-decrement: " + y);

        // - Tulis komentar yang menjelaskan kapan decrement terjadi pada setiap kasus
        /*
         * Pre-decrement (--x): Decrement terjadi SEBELUM nilai digunakan
         * Post-decrement (y--): Decrement terjadi SETELAH nilai digunakan
         */

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        // Latihan 4: Berlatih operator unary plus dan minus
        // - Buat variabel integer positif 'positive' dengan nilai 42
        int positive = 42;

        // - Buat variabel integer negatif 'negative' menggunakan operator unary minus pada positive
        int negative = -positive;

        // - Buat variabel 'backToPositive' menggunakan unary minus pada negative (membuatnya positif lagi)
        int backToPositive = -negative;

        // - Print ketiga variabel tersebut
        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("backToPositive: " + backToPositive);

        // - Demonstrasikan bahwa unary plus tidak mengubah nilai (buat variabel dengan +positive)
        int unaryPlusResult = +positive;
        System.out.println("Unary plus (+positive): " + unaryPlusResult);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        // Latihan 5: Berlatih operator boolean NOT
        // - Buat variabel boolean 'isReady' dengan nilai true
        boolean isReady = true;

        // - Buat boolean lain 'isNotReady' menggunakan operator NOT (!) pada isReady
        boolean isNotReady = !isReady;

        // - Print kedua variabel
        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady: " + isNotReady);

        // - Buat ekspresi boolean yang mengecek apakah suatu angka TIDAK sama dengan nol
        int number = 5;
        boolean isNotZero = !(number == 0);
        System.out.println("Apakah " + number + " tidak sama dengan nol? " + isNotZero);

        // - Rangkai beberapa operator NOT: buat variabel dengan !!isReady dan amati hasilnya
        boolean doubleNot = !!isReady;
        System.out.println("Double NOT (!!isReady): " + doubleNot);
        // Double NOT mengembalikan nilai asli karena NOT NOT = nilai asli

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 6: Gunakan unary operators dalam skenario praktis
        // - Buat variabel 'attempts' dimulai dari 0
        int attempts = 0;

        // - Simulasikan tiga percobaan login yang gagal dengan increment 'attempts' setiap kali
        System.out.println("Attempt: " + (++attempts)); // Attempt 1
        System.out.println("Attempt: " + (++attempts)); // Attempt 2
        System.out.println("Attempt: " + (++attempts)); // Attempt 3

        // - Buat variabel 'lives' dimulai dari 3
        int lives = 3;

        // - Simulasikan kehilangan nyawa dalam game dengan decrement 'lives'
        System.out.println("Lives remaining: " + (--lives)); // 2 lives
        System.out.println("Lives remaining: " + (--lives)); // 1 life
        System.out.println("Lives remaining: " + (--lives)); // 0 lives

        // Latihan 7: Loop counters dengan increment/decrement
        // - Gunakan while loop yang berjalan 5 kali menggunakan post-increment
        System.out.println("\nLoop dengan post-increment:");
        int i = 1;
        while (i <= 5) {
            System.out.println("Loop iteration: " + i);
            i++;
        }

        // - Gunakan while loop yang menghitung mundur dari 3 ke 1 menggunakan post-decrement
        System.out.println("\nCountdown dengan post-decrement:");
        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        // Latihan 8: Skenario increment/decrement kompleks
        // - Buat variabel 'value' dengan nilai awal 5
        int value = 5;

        // Prediksi: value++ akan return 5 lalu value menjadi 6, ++value akan increment dulu jadi 7 lalu return 7
        // Jadi hasilnya: 5 + 7 = 12, value akhir = 7

        // - Hitung dan simpan hasil dari: value++ + ++value
        int complexResult1 = value++ + ++value; // 5 + 7 = 12
        System.out.println("value++ + ++value = " + complexResult1);
        System.out.println("Nilai akhir value: " + value);

        // - Reset value ke 5, lalu hitung: --value + value--
        value = 5;
        // Prediksi: --value akan decrement dulu jadi 4 lalu return 4, value-- akan return 4 lalu decrement jadi 3
        // Jadi hasilnya: 4 + 4 = 8, value akhir = 3
        int complexResult2 = --value + value--; // 4 + 4 = 8
        System.out.println("--value + value-- = " + complexResult2);
        System.out.println("Nilai akhir value: " + value);

        // Latihan 9: Increment/Decrement dengan pemanggilan method
        // - Buat variabel 'score' dengan nilai 10
        int score = 10;

        // - Print hasil dari Math.max(++score, 12)
        System.out.println("Math.max(++score, 12) = " + Math.max(++score, 12)); // score = 11, max(11,12) = 12
        System.out.println("Score setelah pre-increment: " + score);

        // - Reset score ke 10, lalu print hasil dari Math.max(score++, 12)
        score = 10;
        System.out.println("Math.max(score++, 12) = " + Math.max(score++, 12)); // max(10,12) = 12, score = 11
        System.out.println("Score setelah post-increment: " + score);


    }
}