public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        int num1 = 25;
        int num2 = 4;

        int sum = num1 + num2;
        int rest = num1 - num2;
        int multiplication = num1 * num2;
        int division = num1 / num2;
        int modulo = num1 % num2;

        System.out.println("Penjumlahan: " + num1 + " + " + num2 + " = " + sum);
        System.out.println("Pengurangan: " + num1 + " - " + num2 + " = " + rest);
        System.out.println("Perkalian: " + num1 + " * " + num2 + " = " + multiplication);
        System.out.println("Pembagian (integer): " + num1 + " / " + num2 + " = " + division);
        System.out.println("Modulus: " + num1 + " % " + num2 + " = " + modulo);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        int divInt = 17 / 5;
        double divFloat1 = 17.0 / 5;
        double divFloat2 = (double)17 / 5;

        System.out.println("Pembagian integer 17 / 5 = " + divInt);
        System.out.println("Pembagian floating-point 17.0 / 5 = " + divFloat1);
        System.out.println("Pembagian dengan casting (double)17 / 5 = " + divFloat2);

        // ===== KALKULASI PRAKTIS =====
        System.out.println("\n=== KALKULASI PRAKTIS ===");

        double panjang = 12.5;
        double lebar = 8.3;
        double luas = panjang * lebar;
        double keliling = 2 * (panjang + lebar);

        int jumlahBarang = 3;
        double hargaPerBarang = 15.99;
        double pajak = 0.08;
        double totalHarga = jumlahBarang * hargaPerBarang * (1 + pajak);

        double celsius = 25;
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        int totalHari = 50;
        int mingguPenuh = totalHari / 7;
        int hariSisa = totalHari % 7;

        System.out.println(String.format("Luas persegi panjang: %.2f", luas));
        System.out.println(String.format("Keliling persegi panjang: %.2f", keliling));
        System.out.println(String.format("Total harga (dengan pajak 8%%): $%.2f", totalHarga));
        System.out.println(String.format("Suhu dalam Fahrenheit: %.2f F", fahrenheit));
        System.out.println("Dalam 50 hari ada " + mingguPenuh + " minggu penuh dan " + hariSisa + " hari sisa.");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\n=== KALKULASI KOMPLEKS ===");

        double kecepatan = 65.5; // km/jam
        double waktu = 2.75; // jam
        double jarak = kecepatan * waktu;

        double pokok = 1000;
        double sukuBunga = 0.05;
        int waktuTahun = 3;
        double jumlah = pokok * Math.pow(1 + sukuBunga, waktuTahun);

        int[] nilaiUjian = {85, 92, 78, 96, 88};
        int totalNilai = 0;
        for (int nilai : nilaiUjian) {
            totalNilai += nilai;
        }
        double rataRata = (double) totalNilai / nilaiUjian.length;

        System.out.println(String.format("Jarak = kecepatan * waktu = %.2f km/jam * %.2f jam = %.2f km", kecepatan, waktu, jarak));
        System.out.println(String.format("Jumlah dengan bunga majemuk: $%.2f", jumlah));
        System.out.println(String.format("Rata-rata nilai ujian: %.2f", rataRata));
    }
}

