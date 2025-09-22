public class ExpressionPractice {
    public static void main(String[] args) {
        // PRAKTIK SEDERHANA: Expressions, Statements & Block
        // Tujuan: Belajar ngebedain antara expression, statement, sama block

        System.out.println("=== BAGIAN 1: EXPRESSIONS ===");

        int angka1 = 10;
        int angka2 = 5;

        // hitung jumlah
        int total = angka1 + angka2; // expression
        int kali = angka1 * angka2;  // expression juga

        // cek perbandingan
        boolean lebihBesar = angka1 > angka2;

        // string expression
        String sapaan = "Hello" + " Dunia";

        // contoh expression method
        double hasilPangkat = Math.pow(2, 3);

        // tampilkan hasil
        System.out.println("Jumlah: " + total);
        System.out.println("Perkalian: " + kali);
        System.out.println("Apakah angka1 > angka2? " + lebihBesar);
        System.out.println("Sapaan: " + sapaan);
        System.out.println("2 pangkat 3: " + hasilPangkat);

        // ===== STATEMENTS =====
        System.out.println("\n=== BAGIAN 2: STATEMENTS ===");

        int nilaiUjian; // deklarasi
        nilaiUjian = 75; // assignment

        // statement if
        if (nilaiUjian >= 60) {
            System.out.println("LULUS");
        } else {
            System.out.println("GAGAL");
        }

        // for loop statement
        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop ke-" + i);
        }

        // ===== BLOCKS =====
        System.out.println("\n=== BAGIAN 3: BLOCKS ===");

        int nilai = 15;

        if (nilai > 10) {
            String kategori = "Tinggi";
            System.out.println("Nilai: " + nilai);
            System.out.println("Kategori: " + kategori);
        }

        // for block
        for (int i = 0; i < 3; i++) {
            int iterasi = i + 1;
            System.out.println("Iterasi ke-" + iterasi);
        }

        // SCOPING TEST
        System.out.println("\n=== DEMO SCOPE VARIABEL ===");

        int variabelLuar = 100;

        {
            int variabelDalam = 50;
            System.out.println("Dalam block - Luar: " + variabelLuar);
            System.out.println("Dalam block - Dalam: " + variabelDalam);

            // ubah nilai variabel luar
            variabelLuar += 25;
        }

        System.out.println("Setelah block - variabelLuar: " + variabelLuar);

        // baris di bawah ini error kalau di-uncomment
        // System.out.println(variabelDalam); // --> ERROR, variabelDalam gak dikenal di sini
    }
}