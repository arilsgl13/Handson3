package Task7;

public class ExpressionPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Expression, Statement & Block
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara expressions, statements, dan blocks.
         */

        // ===== EXPRESSIONS =====
        System.out.println("=== EXPRESSIONS ===");

        // Latihan 1: Buat arithmetic expressions dan simpan hasilnya
        int a = 10;
        int b = 5;

        // - Buat expression yang menjumlahkan a dan b, simpan dalam variabel 'sum'
        int sum = a + b;  // arithmetic expression: 10 + 5

        // - Buat expression yang mengalikan a dan b, simpan dalam variabel 'product'
        int product = a * b;  // arithmetic expression: 10 * 5

        // - Buat boolean expression yang mengecek apakah a lebih besar dari b
        boolean isGreater = a > b;  // relational expression: 10 > 5

        // - Buat string expression yang menggabungkan "Hello" dan "World"
        String greeting = "Hello" + " " + "World";  // string concatenation expression

        // - Buat method call expression menggunakan Math.pow(2, 3)
        double powerResult = Math.pow(2, 3);  // method call expression

        // - Print semua hasil expression dengan label yang deskriptif
        System.out.println("Sum of " + a + " and " + b + " = " + sum);
        System.out.println("Product of " + a + " and " + b + " = " + product);
        System.out.println("Is " + a + " greater than " + b + "? " + isGreater);
        System.out.println("String concatenation result: " + greeting);
        System.out.println("Math.pow(2, 3) = " + powerResult);

        // ===== STATEMENTS =====
        System.out.println("\n=== STATEMENTS ===");

        // Latihan 2: Buat berbagai jenis statements
        // - Buat declaration statement untuk variabel integer 'score'
        int score;  // declaration statement

        // - Buat assignment statement untuk memberikan nilai 85 ke score
        score = 85;  // assignment statement

        // - Buat conditional statement yang mencetak "Pass" jika score >= 60, "Fail" jika sebaliknya
        if (score >= 60) {  // conditional statement
            System.out.println("Result: Pass (Score: " + score + ")");
        } else {
            System.out.println("Result: Fail (Score: " + score + ")");
        }

        // - Buat loop statement yang mencetak angka 1 sampai 3
        System.out.print("Loop output: ");
        for (int i = 1; i <= 3; i++) {  // loop statement
            System.out.print(i + " ");
        }
        System.out.println(); // newline after loop

        // ===== BLOCKS =====
        System.out.println("\n=== BLOCKS ===");

        // Latihan 3: Buat dan gunakan blocks
        int x = 15;

        // - Buat if block yang mengecek apakah x > 10
        // Di dalam block, deklarasikan variabel 'category' dan assign "High"
        // Print kedua nilai x dan category
        if (x > 10) {  // if statement with block
            String category = "High";  // variable declaration inside block
            System.out.println("x = " + x + ", category = " + category);
        }

        // - Buat for loop block yang melakukan iterasi 3 kali
        // Di dalam block, deklarasikan variabel 'iteration' yang menunjukkan nomor loop saat ini
        // Print nomor iterasi
        System.out.println("For loop iterations:");
        for (int i = 1; i <= 3; i++) {  // for loop with block
            String iteration = "Iteration " + i;  // variable declaration inside loop block
            System.out.println(iteration);
        }

        // Latihan 4: Demonstrasikan variable scope dengan blocks
        int outerVariable = 100;
        System.out.println("outerVariable before block: " + outerVariable);

        {  // standalone block
            // - Di dalam block ini, deklarasikan variabel 'innerVariable' dengan nilai 50
            int innerVariable = 50;  // variable scoped to this block only

            // - Print kedua outerVariable dan innerVariable
            System.out.println("Inside block - outerVariable: " + outerVariable);
            System.out.println("Inside block - innerVariable: " + innerVariable);

            // - Modifikasi outerVariable di dalam block ini (tambahkan 25)
            outerVariable += 25;  // modifying outer variable from inside block
            System.out.println("Inside block - outerVariable after modification: " + outerVariable);
        }

        // - Print outerVariable setelah block (seharusnya menunjukkan nilai yang sudah dimodifikasi)
        System.out.println("outerVariable after block: " + outerVariable);

        // - Coba print innerVariable di sini - apa yang terjadi? (Comment baris ini setelah testing)
        // System.out.println("innerVariable outside block: " + innerVariable);
        // ERROR: innerVariable tidak dapat diakses di luar block karena scope-nya terbatas pada block di atas

        System.out.println("\n=== PENJELASAN KONSEP ===");
        System.out.println("1. EXPRESSIONS: Menghasilkan nilai (a + b, Math.pow(2,3), a > b)");
        System.out.println("2. STATEMENTS: Melakukan aksi (assignment, if, for, declaration)");
        System.out.println("3. BLOCKS: Mengelompokkan statements dengan curly braces { }");
        System.out.println("4. SCOPE: Variable dalam block hanya bisa diakses di dalam block tersebut");

        System.out.println("\n=== LATIHAN SELESAI ===");
        System.out.println("Semua konsep expression, statement, dan block berhasil dipraktikkan!");
    }
}