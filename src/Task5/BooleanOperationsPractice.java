package Task5;

public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        boolean canAccessAdminPanel = isLoggedIn && hasPermission;
        System.out.println("User dapat akses admin panel: " + canAccessAdminPanel);

        // - Test keempat kombinasi operator AND:
        // true && true, true && false, false && true, false && false
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true
        boolean isWeekend = false;
        boolean isHoliday = true;

        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("Hari ini adalah hari libur: " + isDayOff);

        // - Test keempat kombinasi operator OR:
        // true || true, true || false, false || true, false || false
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: Berlatih operator NOT (!)
        // - Buat variabel boolean: isRaining = true
        boolean isRaining = true;

        // - Gunakan operator NOT untuk membuat variabel 'isSunny'
        boolean isSunny = !isRaining;
        System.out.println("Sedang hujan: " + isRaining);
        System.out.println("Cuaca cerah: " + isSunny);

        // - Terapkan operator NOT dua kali (!(!isRaining)) dan amati hasilnya
        boolean doubleNot = !(!isRaining);
        System.out.println("Double NOT (!(!isRaining)): " + doubleNot + " - Kembali ke nilai asli");

        // - Gunakan NOT dengan perbandingan: !(5 > 3) dan jelaskan hasilnya
        boolean notComparison = !(5 > 3);
        System.out.println("!(5 > 3) = " + notComparison + " - Karena 5 > 3 adalah true, maka !true = false");

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Latihan 4: Gabungkan beberapa operator boolean
        // - Buat variabel untuk evaluasi siswa
        // attendanceGood = true, gradesHigh = false, behaviorGood = true
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        // - Buat ekspresi untuk "siswa outstanding": attendanceGood && gradesHigh && behaviorGood
        boolean outstandingStudent = attendanceGood && gradesHigh && behaviorGood;
        System.out.println("Siswa outstanding: " + outstandingStudent);

        // - Buat ekspresi untuk "siswa memuaskan": attendanceGood && (gradesHigh || behaviorGood)
        boolean satisfactoryStudent = attendanceGood && (gradesHigh || behaviorGood);
        System.out.println("Siswa memuaskan: " + satisfactoryStudent);

        // - Buat ekspresi untuk "perlu perbaikan": !attendanceGood || !behaviorGood
        boolean needsImprovement = !attendanceGood || !behaviorGood;
        System.out.println("Perlu perbaikan: " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        // - Buat variabel untuk sistem keamanan
        // hasKeyCard = true, knowsPassword = false, isAuthorizedTime = true, isEmergency = false
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // - Buat logika untuk akses normal: hasKeyCard && knowsPassword && isAuthorizedTime
        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal diizinkan: " + normalAccess);

        // - Buat logika untuk akses darurat: isEmergency || (hasKeyCard && isAuthorizedTime)
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat diizinkan: " + emergencyAccess);

        // - Buat logika untuk akses ditolak: !(akses normal OR akses darurat)
        boolean accessDenied = !(normalAccess || emergencyAccess);
        System.out.println("Akses ditolak: " + accessDenied);

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        // - Buat variabel kondisi cuaca
        // isRaining = false, isSnowing = true, temperature = -5, isCloudy = true
        boolean isRainingWeather = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // - Tentukan apakah cuaca bagus untuk aktivitas outdoor
        // Cuaca bagus: tidak hujan AND tidak salju AND suhu > 0
        boolean goodWeatherForOutdoor = !isRainingWeather && !isSnowing && (temperature > 0);
        System.out.println("Cuaca bagus untuk outdoor: " + goodWeatherForOutdoor);

        // - Tentukan apakah Anda butuh payung: isRaining OR (isCloudy AND temperature > 20)
        boolean needUmbrella = isRainingWeather || (isCloudy && temperature > 20);
        System.out.println("Perlu payung: " + needUmbrella);

        // - Tentukan apakah jalan mungkin berbahaya: isSnowing OR (isRaining AND temperature < 5)
        boolean dangerousRoad = isSnowing || (isRainingWeather && temperature < 5);
        System.out.println("Jalan mungkin berbahaya: " + dangerousRoad);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Demonstrasikan perilaku short-circuit dengan AND
        // - Buat variabel: a = 5, b = 0
        int a = 5;
        int b = 0;

        // - Buat ekspresi boolean: (b != 0) && (a / b > 2)
        // Ini TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeAndExpression = (b != 0) && (a / b > 2);
        System.out.println("Short-circuit AND - Aman dari division by zero: " + safeAndExpression);
        System.out.println("Penjelasan: Karena (b != 0) adalah false, ekspresi kedua tidak dievaluasi");

        // - Buat ekspresi lain: (b == 0) || (a / b > 2)
        // Ini juga TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean safeOrExpression = (b == 0) || (a / b > 2);
        System.out.println("Short-circuit OR - Aman dari division by zero: " + safeOrExpression);
        System.out.println("Penjelasan: Karena (b == 0) adalah true, ekspresi kedua tidak dievaluasi");

        // - Jelaskan dalam komentar mengapa ekspresi ini aman
        /*
         * Kedua ekspresi ini aman karena evaluasi short-circuit:
         * - Pada AND (&&): Jika operand pertama false, operand kedua tidak dievaluasi
         * - Pada OR (||): Jika operand pertama true, operand kedua tidak dievaluasi
         * Ini mencegah division by zero karena operasi pembagian tidak pernah dijalankan
         */

        // Latihan 8: Short-circuit dengan pemanggilan method (simulasi)
        // - Buat variabel untuk simulasi operasi mahal
        // expensiveCheck1 = false, expensiveCheck2 = true
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // - Simulasikan AND short-circuit: expensiveCheck1 && expensiveCheck2
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        boolean andShortCircuit = expensiveCheck1 && expensiveCheck2;
        System.out.println("AND Short-circuit result: " + andShortCircuit);
        System.out.println("Hanya expensiveCheck1 yang akan 'dipanggil', expensiveCheck2 di-skip karena expensiveCheck1 false");

        // - Simulasikan OR short-circuit: expensiveCheck2 || expensiveCheck1
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        boolean orShortCircuit = expensiveCheck2 || expensiveCheck1;
        System.out.println("OR Short-circuit result: " + orShortCircuit);
        System.out.println("Hanya expensiveCheck2 yang akan 'dipanggil', expensiveCheck1 di-skip karena expensiveCheck2 true");

        System.out.println("\n=== LATIHAN SELESAI ===");
        System.out.println("Semua operasi boolean telah berhasil dijalankan tanpa error!");
    }
}
