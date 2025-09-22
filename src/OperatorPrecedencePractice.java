public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        // Latihan Operator Precedence - Dibuat untuk latihan logika dasar

        System.out.println("=== LATIHAN OPERATOR ARITMATIKA ===");

        int angka1 = 10, angka2 = 5, angka3 = 2;

        // Prediksi: 5*2=10, 10+10=20
        System.out.println("angka1 + angka2 * angka3 = " + (angka1 + angka2 * angka3));

        // Ini hasil kalau pakai tanda kurung
        System.out.println("(angka1 + angka2) * angka3 = " + ((angka1 + angka2) * angka3));

        // Campuran *, +, dan /
        System.out.println("angka1 * angka2 + angka3 / 2 = " + (angka1 * angka2 + angka3 / 2));

        // Urutan evaluasi: / dan * lebih dulu
        System.out.println("angka1 / angka2 + angka3 * 2 = " + (angka1 / angka2 + angka3 * 2));

        System.out.println("\n=== PERBANDINGAN DAN ARITMATIKA ===");

        int x = 15, y = 10, z = 20;

        // 15 + 10 > 20 - 5 => 25 > 15 => true
        System.out.println("x + y > z - 5 = " + (x + y > z - 5));

        // x > y + z / 4 => 15 > 10 + 5 => 15 > 15 => false
        System.out.println("x > y + z / 4 = " + (x > y + z / 4));

        // Dengan tanda kurung
        System.out.println("(x + y > z - 5) && x < z = " + ((x + y > z - 5) && x < z));

        // Kombinasi ekspresi logika
        boolean hasil = x * 2 + y > z && y < x + 5;
        System.out.println("x * 2 + y > z && y < x + 5 = " + hasil);

        System.out.println("\n=== OPERATOR LOGIKA ===");

        boolean p = true, q = false, r = true;

        System.out.println("p && q || r = " + (p && q || r)); // && dievaluasi dulu
        System.out.println("p || q && r = " + (p || q && r));
        System.out.println("!p && q || r = " + (!p && q || r));
        System.out.println("p && (q || r) = " + (p && (q || r)));

        System.out.println("\n=== UNARY OPERATOR ===");

        int nilai = 8;

        System.out.println("++nilai * 2 = " + (++nilai * 2)); // jadi 9 * 2
        nilai = 8;
        System.out.println("nilai++ * 2 = " + (nilai++ * 2)); // tetap 8 * 2
        nilai = 8;
        System.out.println("-nilai + 10 = " + (-nilai + 10)); // -8 + 10 = 2

        System.out.println("\n=== ASSIGNMENT DAN PRECEDENCE ===");

        int a = 5, b = 10;

        a += b * 2; // b*2 = 20, a = 5 + 20 = 25
        System.out.println("a += b * 2 -> " + a);

        a = 5;
        a *= b + 3; // 10 + 3 = 13, 5 * 13 = 65
        System.out.println("a *= b + 3 -> " + a);

        a = (b > 5) ? b * 2 : b / 2; // b > 5 => true => 20
        System.out.println("a = (b > 5) ? b * 2 : b / 2 -> " + a);

        System.out.println("\n=== TANDA KURUNG ===");

        int c = 2, d = 6;

        System.out.println("a + b * c - d = " + (a + b * c - d));
        System.out.println("(a + b) * (c - d) = " + ((a + b) * (c - d)));

        System.out.println("a > b && c < d || a == b = " + (a > b && c < d || a == b));
        System.out.println("a > b && (c < d || a == b) = " + (a > b && (c < d || a == b)));

        boolean ekspresi = ((a + b) * c) / (d - 2) > (a - b);
        System.out.println("((a + b) * c) / (d - 2) > (a - b) = " + ekspresi);
    }
}