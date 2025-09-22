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

        // - Bandingkan firstNum > secondNum dan print hasilnya dengan pesan deskriptif
        // - Bandingkan firstNum < secondNum dan print hasilnya dengan pesan deskripif
        System.out.println("Apakah firstNum > secondNum? " + (firstNum > secondNum));
        System.out.println("Apakah firstNum < secondNum? " + (firstNum < secondNum));
        System.out.println("Apakah firstNum >= secondNum? " + (firstNum >= secondNum));
        System.out.println("Apakah firstNum <= secondNum? " + (firstNum <= secondNum));
        System.out.println("Apakah firstNum == secondNum? " + (firstNum == secondNum));
        System.out.println("Apakah firstNum != secondNum? " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\\n=== PERBANDINGAN FLOATING-POINT ===");

        // Latihan 2: Bekerja dengan perbandingan angka floating-point
        // - Buat dua variabel double: price1 = 19.99, price2 = 20.0
        double price1 = 19.99;
        double price2 = 20.0;
        // - Bandingkan harga mana yang lebih murah menggunakan operator perbandingan yang sesuai
        if (price1 < price2) {
            System.out.println("price1 lebih murah dari price2");
        } else if (price1 > price2) {
            System.out.println("price2 lebih murah dari price1");
        } else {
            System.out.println("Kedua harga sama");
        }
        // - Periksa apakah perbedaan antara harga kurang dari 1.0
        double difference = Math.abs(price1 - price2);
        System.out.println("Perbedaan harga: " + difference);
        if (difference < 1.0) {
            System.out.println("Perbedaan harga kurang dari 1.0");
        } else {
            System.out.println("Perbedaan harga 1.0 atau lebih");
        }

        // - Buat skenario dimana dua nilai double seharusnya "sama" tetapi tidak karena presisi
        // Contoh: 0.1 + 0.2 dibandingkan dengan 0.3
        double a = 0.1;
        double b = 0.2;
        double c = 0.3;

        System.out.println("0.1 + 0.2 = " + (a + b));
        System.out.println("Apakah 0.1 + 0.2 == 0.3 ? " + ((a + b) == c));
        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\\n=== PERBANDINGAN KARAKTER ===");

        // Latihan 3: Bandingkan karakter menggunakan operator perbandingan
        // - Buat dua variabel char: letter1 = 'A', letter2 = 'B'
        char letter1 = 'A';
        char letter2 = 'B';
        // - Bandingkan letter1 < letter2 dan jelaskan mengapa hasilnya masuk akal (nilai ASCII)
        System.out.println("Apakah 'A' < 'B'? " + (letter1 < letter2));
        System.out.println("Karena ASCII 'A' = " + (int)letter1 + " dan 'B' = " + (int)letter2);
        // - Bandingkan huruf kecil dengan huruf besar dan amati hasilnya
        char lower = 'a';
        char upper = 'A';
        System.out.println("ASCII 'a' = " + (int)lower);
        System.out.println("ASCII 'A' = " + (int)upper);
        System.out.println("Apakah 'a' > 'A'? " + (lower > upper));
        // - Periksa apakah suatu karakter adalah digit dengan membandingkannya dengan '0' dan '9'
        char digit = '5';
        System.out.println("Karakter yang diuji: " + digit);
        if (digit >= '0' && digit <= '9') {
            System.out.println(digit + " adalah digit.");
        } else {
            System.out.println(digit + " bukan digit.");
        }
        // ===== PERBANDINGAN STRING =====
        System.out.println("\\n=== PERBANDINGAN STRING ===");

        // Latihan 4: Pahami jebakan perbandingan string dan metode yang benar
        // - Buat dua variabel String dengan konten yang sama: name1 = "Java", name2 = "Java"
        String name1 = "Java";
        String name2 = "Java";
        // - Bandingkan name1 == name2 dan print hasilnya
        System.out.println("name1 == name2 ? " + (name1 == name2));
        // - Buat string lain: name3 = new String("Java")
        String name3 = new String("Java");
        // - Bandingkan name1 == name3 dan print hasilnya - jelaskan mengapa berbeda dari di atas
        System.out.println("name1 == name3 ? " + (name1 == name3));
        // - Gunakan metode .equals() untuk membandingkan name1 dan name3 dengan benar
        System.out.println("name1.equals(name3) ? " + name1.equals(name3));
        // - Demonstrasikan perbandingan case-sensitive dengan .equals()
        String name4 = "java";
        System.out.println("name1.equals(name4) ? " + name1.equals(name4));
        // - Demonstrasikan perbandingan case-insensitive dengan .equalsIgnoreCase()
        System.out.println("name1.equalsIgnoreCase(name4) ? " + name1.equalsIgnoreCase(name4));
        // ===== APLIKASI PRAKTIS =====
        System.out.println("\\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Gunakan perbandingan dalam skenario dunia nyata
        // - Buat variabel untuk pengecekan nilai siswa
        // grade = 85, passingGrade = 60, honorRoll = 90
        int grade = 85;
        int passingGrade = 60;
        int honorRoll = 90;
        // - Periksa apakah siswa lulus menggunakan operator perbandingan
        boolean isPassing = grade >= passingGrade;
        System.out.println("Apakah siswa lulus? " + isPassing);
        // - Periksa apakah siswa memenuhi syarat untuk honor roll
        boolean isHonorRoll = grade >= honorRoll;
        System.out.println("Apakah siswa masuk honor roll? " + isHonorRoll);

        // - Buat skenario verifikasi usia
        // age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21
        int age = 17;
        int drivingAge = 16;
        int votingAge = 18;
        int drinkingAge = 21;
        // - Periksa kelayakan untuk mengemudi, memilih, dan minum menggunakan perbandingan
        boolean canDrive = age >= drivingAge;
        System.out.println("Boleh mengemudi? " + canDrive);


        boolean canVote = age >= votingAge;
        System.out.println("Boleh memilih? " + canVote);


        boolean canDrink = age >= drinkingAge;
        System.out.println("Boleh minum alkohol? " + canDrink);
        // Latihan 6: Skenario shopping dan discount
        // - Buat variabel untuk skenario belanja
        // originalPrice = 100, discountThreshold = 50, customerAge = 65, seniorAge = 60
        double originalPrice = 100;
        double discountThreshold = 50;
        int customerAge = 65;
        int seniorAge = 60;
        // - Periksa apakah pembelian memenuhi syarat untuk diskon bulk (harga > threshold)
        boolean bulkDiscount = originalPrice > discountThreshold;
        System.out.println("Memenuhi syarat diskon bulk? " + bulkDiscount);

        // - Periksa apakah pelanggan memenuhi syarat untuk diskon senior
        boolean seniorDiscount = customerAge >= seniorAge;
        System.out.println("Memenuhi syarat diskon senior? " + seniorDiscount);

        // - Gabungkan kondisi untuk menentukan kelayakan akhir
        boolean eligibleForDiscount = bulkDiscount || seniorDiscount;
        System.out.println("Pelanggan berhak mendapatkan diskon? " + eligibleForDiscount);
        // ===== PENGUJIAN BATAS =====
        System.out.println("\\n=== PENGUJIAN BATAS ===");

        // Latihan 7: Test edge cases dan kondisi batas
        // - Buat variabel 'score' dengan nilai 100
        int score = 100;
        // - Periksa apakah score berada dalam rentang yang valid (0 sampai 100) menggunakan dua operasi perbandingan
        boolean validScore = (score >= 0) && (score <= 100);
        System.out.println("Apakah score valid? " + validScore);

        // - Test nilai batas: apa yang terjadi dengan score = 0, score = 100, score = -1, score = 101
        int[] testScores = {0, 100, -1, 101};
        for (int s : testScores) {
            System.out.println("Score = " + s + " valid? " + ((s >= 0) && (s <= 100)));
        }

        // - Buat pengecekan rentang suhu (rentang valid: -10 sampai 40 derajat Celsius)
        int temperature = 25;
        boolean validTemperature = (temperature >= -10) && (temperature <= 40);
        System.out.println("Apakah suhu valid? " + validTemperature);

        // Latihan 8: Rantai perbandingan dan kondisi kompleks
        // - Buat variabel: height = 175, minHeight = 160, maxHeight = 200
        int height = 175;
        int minHeight = 160;
        int maxHeight = 200;
        boolean validHeight = (height >= minHeight) && (height <= maxHeight);
        System.out.println("Apakah tinggi berada dalam rentang yang diterima? " + validHeight);

        // - Periksa apakah tinggi berada dalam rentang yang dapat diterima menggunakan operator perbandingan
        // - Buat sistem penilaian menggunakan beberapa perbandingan:
        // score >= 90: "A", score >= 80: "B", score >= 70: "C", score >= 60: "D", selainnya: "F"
        if (score >= 90) {
            System.out.println("Nilai: A");
        } else if (score >= 80) {
            System.out.println("Nilai: B");
        } else if (score >= 70) {
            System.out.println("Nilai: C");
        } else if (score >= 60) {
            System.out.println("Nilai: D");
        } else {
            System.out.println("Nilai: F");
        }
    }
}