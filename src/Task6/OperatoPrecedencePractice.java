package Task6;

public class OperatoPrecedencePractice {
        public static void main(String[] args) {
            /*
             * PRAKTIK HANDS-ON: Operator Precedence
             *
             * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
             * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
             */

            // ===== PRECEDENCE OPERATOR ARITMATIKA =====
            System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

            // Latihan 1: Precedence aritmatika dasar
            // - Buat variabel: a = 10, b = 5, c = 2
            int a = 10, b = 5, c = 2;

            // - Hitung hasil dari: a + b * c
            // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
            // - Tambahkan komentar dengan prediksi vs hasil aktual
            int result1 = a + b * c;  // Prediksi: 10 + (5 * 2) = 10 + 10 = 20
            System.out.println("a + b * c = " + result1 + " (Prediksi: 20, Aktual: " + result1 + ")");
            System.out.println("Urutan: b * c dulu (karena * precedence > +), lalu + a");

            // - Hitung hasil dari: (a + b) * c
            // - Bandingkan dengan hasil sebelumnya
            int result2 = (a + b) * c;  // (10 + 5) * 2 = 15 * 2 = 30
            System.out.println("(a + b) * c = " + result2);
            System.out.println("Perbedaan: Tanda kurung memaksa penjumlahan terjadi dulu");

            // - Hitung hasil dari: a * b + c / 2
            // - Jelaskan urutan operasi dalam komentar
            int result3 = a * b + c / 2;  // (10 * 5) + (2 / 2) = 50 + 1 = 51
            System.out.println("a * b + c / 2 = " + result3);
            System.out.println("Urutan: 1) a * b = 50, 2) c / 2 = 1, 3) 50 + 1 = 51");

            // - Hitung hasil dari: a / b + c * 2
            // - Tunjukkan evaluasi step-by-step dalam komentar
            int result4 = a / b + c * 2;
            System.out.println("a / b + c * 2 = " + result4);
            System.out.println("Step-by-step: 1) a / b = 10/5 = 2, 2) c * 2 = 2*2 = 4, 3) 2 + 4 = 6");

            // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
            System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

            // Latihan 2: Mencampur operator aritmatika dan perbandingan
            // - Buat variabel: x = 15, y = 10, z = 20
            int x = 15, y = 10, z = 20;

            // - Evaluasi: x + y > z - 5
            // - Uraikan urutan evaluasi dalam komentar
            boolean comp1 = x + y > z - 5;  // (15 + 10) > (20 - 5) = 25 > 15 = true
            System.out.println("x + y > z - 5 = " + comp1);
            System.out.println("Urutan: 1) x + y = 25, 2) z - 5 = 15, 3) 25 > 15 = true");

            // - Evaluasi: x > y + z / 4
            // - Jelaskan operasi mana yang terjadi lebih dulu
            boolean comp2 = x > y + z / 4;  // 15 > (10 + (20 / 4)) = 15 > (10 + 5) = 15 > 15 = false
            System.out.println("x > y + z / 4 = " + comp2);
            System.out.println("Urutan: 1) z / 4 = 5, 2) y + 5 = 15, 3) 15 > 15 = false");

            // - Evaluasi: (x + y) > (z - 5) && x < z
            // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
            boolean comp3 = (x + y) > (z - 5) && x < z;  // (25) > (15) && 15 < 20 = true && true = true
            System.out.println("(x + y) > (z - 5) && x < z = " + comp3);
            System.out.println("Tanda kurung memaksa aritmatika selesai dulu, lalu perbandingan, lalu &&");

            // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
            // - Prediksi hasilnya, lalu verifikasi
            boolean comp4 = x * 2 + y > z && y < x + 5;  // (30 + 10) > 20 && 10 < 20 = 40 > 20 && true = true && true = true
            System.out.println("x * 2 + y > z && y < x + 5 = " + comp4);
            System.out.println("Prediksi: true, Verifikasi: " + comp4);

            // ===== PRECEDENCE OPERATOR LOGIKA =====
            System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

            // Latihan 3: Memahami precedence operator logika
            // - Buat variabel boolean: p = true, q = false, r = true
            boolean p = true, q = false, r = true;

            // - Evaluasi: p && q || r
            // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
            boolean logic1 = p && q || r;  // (true && false) || true = false || true = true
            System.out.println("p && q || r = " + logic1);
            System.out.println("&& dieksekusi dulu karena precedence > ||: (p && q) || r");

            // - Evaluasi: p || q && r
            // - Bandingkan dengan hasil sebelumnya
            boolean logic2 = p || q && r;  // true || (false && true) = true || false = true
            System.out.println("p || q && r = " + logic2);
            System.out.println("Sama dengan sebelumnya: && tetap dulu, hasil: p || (q && r)");

            // - Evaluasi: !p && q || r
            // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
            boolean logic3 = !p && q || r;  // (!true) && false || true = false && false || true = false || true = true
            System.out.println("!p && q || r = " + logic3);
            System.out.println("Urutan: 1) !p = false, 2) false && q = false, 3) false || r = true");

            // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
            // - Bandingkan dengan p && q || r
            boolean logic4 = p && (q || r);  // true && (false || true) = true && true = true
            System.out.println("p && (q || r) = " + logic4);
            System.out.println("Berbeda dengan p && q || r: tanda kurung memaksa || dulu");

            // ===== TIPE OPERATOR CAMPURAN =====
            System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

            // Latihan 4: Menggabungkan operator aritmatika, perbandingan, dan logika
            // - Buat variabel: num1 = 25, num2 = 15, num3 = 30
            int num1 = 25, num2 = 15, num3 = 30;

            // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
            // - Uraikan urutan evaluasi lengkap
            boolean mixed1 = num1 > num2 + 5 && num3 / 2 < num1;
            System.out.println("num1 > num2 + 5 && num3 / 2 < num1 = " + mixed1);
            System.out.println("Urutan: 1) num2 + 5 = 20, 2) num3 / 2 = 15, 3) 25 > 20 = true, 4) 15 < 25 = true, 5) true && true = true");

            // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
            // - Tunjukkan evaluasi step-by-step
            boolean mixed2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
            System.out.println("num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10 = " + mixed2);
            System.out.println("Step: 1) 25+15=40, 2) 30-25=5, 3) 40>30=true, 4) 5<10=true, 5) 15>10=true, 6) true&&true=true, 7) true||true=true");

            // - Gunakan tanda kurung untuk memaksa evaluasi berbeda: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
            // - Bandingkan hasil dan jelaskan perbedaannya
            boolean mixed3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
            System.out.println("(num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10 = " + mixed3);
            System.out.println("Dengan kurung: OR dieksekusi dulu, lalu baru AND dengan num2 > 10");

            // ===== UNARY OPERATORS DAN PRECEDENCE =====
            System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

            // Latihan 5: Unary operators dengan operasi lain
            // - Buat variabel: value = 8
            int value = 8;

            // - Evaluasi: ++value * 2
            // - Jelaskan operasi mana yang terjadi lebih dulu
            int unary1 = ++value * 2;  // value menjadi 9 dulu, lalu 9 * 2 = 18
            System.out.println("++value * 2 = " + unary1 + " (value sekarang: " + value + ")");
            System.out.println("Pre-increment (++) memiliki precedence tinggi, jadi value di-increment dulu menjadi 9");

            // - Reset value ke 8, lalu evaluasi: value++ * 2
            // - Bandingkan dengan hasil sebelumnya
            value = 8;
            int unary2 = value++ * 2;  // 8 * 2 = 16, lalu value menjadi 9
            System.out.println("value++ * 2 = " + unary2 + " (value sekarang: " + value + ")");
            System.out.println("Post-increment: nilai lama (8) digunakan dulu untuk perkalian, lalu di-increment");

            // - Reset value ke 8, lalu evaluasi: 2 * ++value
            // - Amati urutan evaluasi
            value = 8;
            int unary3 = 2 * ++value;  // value menjadi 9 dulu, lalu 2 * 9 = 18
            System.out.println("2 * ++value = " + unary3 + " (value sekarang: " + value + ")");
            System.out.println("Pre-increment tetap terjadi dulu sebelum perkalian");

            // - Reset value ke 8, lalu evaluasi: -value + 10
            // - Tunjukkan bagaimana unary minus memiliki precedence tinggi
            value = 8;
            int unary4 = -value + 10;  // -(8) + 10 = -8 + 10 = 2
            System.out.println("-value + 10 = " + unary4);
            System.out.println("Unary minus (-) memiliki precedence tinggi: -(value) dihitung dulu");

            // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
            System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

            // Latihan 6: Operator assignment dan precedence
            // - Buat variabel: a = 5, b = 10
            a = 5;
            b = 10;

            // - Evaluasi dan jelaskan: a += b * 2
            // - Tunjukkan bahwa aritmatika terjadi sebelum assignment
            a += b * 2;  // a = a + (b * 2) = 5 + (10 * 2) = 5 + 20 = 25
            System.out.println("a += b * 2, a sekarang = " + a);
            System.out.println("Aritmatika (b * 2) dihitung dulu, lalu assignment (a += hasil)");

            // - Reset a ke 5, lalu evaluasi: a *= b + 3
            // - Jelaskan urutan evaluasi
            a = 5;
            a *= b + 3;  // a = a * (b + 3) = 5 * (10 + 3) = 5 * 13 = 65
            System.out.println("a *= b + 3, a sekarang = " + a);
            System.out.println("Urutan: 1) b + 3 = 13, 2) a = a * 13 = 5 * 13 = 65");

            // - Evaluasi: a = b > 5 ? b * 2 : b / 2
            // - Tunjukkan bagaimana ternary operator bekerja dengan assignment
            a = b > 5 ? b * 2 : b / 2;  // 10 > 5 ? 10 * 2 : 10 / 2 = true ? 20 : 5 = 20
            System.out.println("a = b > 5 ? b * 2 : b / 2, a sekarang = " + a);
            System.out.println("Ternary: 1) evaluasi kondisi, 2) pilih operasi, 3) assign hasil");

            // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
            System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

            // Latihan 7: Menggunakan tanda kurung untuk mengontrol evaluasi
            // - Buat variabel: a = 8, b = 4, c = 2, d = 6
            a = 8; b = 4; c = 2; int d = 6;

            // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
            // - Tunjukkan langkah kalkulasi untuk keduanya
            int paren1 = a + b * c - d;  // 8 + (4 * 2) - 6 = 8 + 8 - 6 = 10
            int paren2 = (a + b) * (c - d);  // (8 + 4) * (2 - 6) = 12 * (-4) = -48
            System.out.println("a + b * c - d = " + paren1);
            System.out.println("Kalkulasi: 8 + (4*2) - 6 = 8 + 8 - 6 = 10");
            System.out.println("(a + b) * (c - d) = " + paren2);
            System.out.println("Kalkulasi: (8+4) * (2-6) = 12 * (-4) = -48");

            // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
            // - Jelaskan bagaimana tanda kurung mengubah logika
            boolean logic5 = a > b && c < d || a == b;  // (8>4) && (2<6) || (8==4) = true && true || false = true || false = true
            boolean logic6 = a > b && (c < d || a == b);  // (8>4) && ((2<6) || (8==4)) = true && (true || false) = true && true = true
            System.out.println("a > b && c < d || a == b = " + logic5);
            System.out.println("a > b && (c < d || a == b) = " + logic6);
            System.out.println("Tanpa kurung: && dulu, lalu ||. Dengan kurung: || dalam kurung dulu");

            // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
            // - Contoh: ((a + b) * c) / (d - 2) > (a - b)
            // - Tunjukkan evaluasi step-by-step
            boolean complex = ((a + b) * c) / (d - 2) > (a - b);
            System.out.println("((a + b) * c) / (d - 2) > (a - b) = " + complex);
            System.out.println("Step-by-step:");
            System.out.println("1) a + b = 8 + 4 = 12");
            System.out.println("2) (a + b) * c = 12 * 2 = 24");
            System.out.println("3) d - 2 = 6 - 2 = 4");
            System.out.println("4) ((a + b) * c) / (d - 2) = 24 / 4 = 6");
            System.out.println("5) a - b = 8 - 4 = 4");
            System.out.println("6) 6 > 4 = " + complex);

            System.out.println("\n=== LATIHAN SELESAI ===");
            System.out.println("Semua operator precedence berhasil dipraktikkan tanpa error!");
        }
    }
