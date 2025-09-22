public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: AND
        boolean isLoggedIn = true;
        boolean hasPermission = false;
        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("User bisa akses admin panel? " + canAccessAdmin);

        // Cek kombinasi AND
        System.out.println("true && true = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("false && true = " + (false && true));
        System.out.println("false && false = " + (false && false));

        // Latihan 2: OR
        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("Apakah hari ini libur? " + isDayOff);

        // Cek kombinasi OR
        System.out.println("true || true = " + (true || true));
        System.out.println("true || false = " + (true || false));
        System.out.println("false || true = " + (false || true));
        System.out.println("false || false = " + (false || false));

        // Latihan 3: NOT
        boolean isRaining = true;
        boolean isSunny = !isRaining;
        System.out.println("Sedang hujan? " + isRaining);
        System.out.println("Apakah cerah? " + isSunny);

        boolean doubleNot = !(!isRaining);
        System.out.println("Hasil dari !(!isRaining): " + doubleNot);

        boolean comparison = !(5 > 3);
        System.out.println("!(5 > 3) = " + comparison);
        System.out.println("Karena 5 > 3 adalah true, maka !(true) = false");

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        boolean isOutstanding = attendanceGood && gradesHigh && behaviorGood;
        boolean isSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        boolean needsImprovement = !attendanceGood || !behaviorGood;

        System.out.println("Siswa outstanding? " + isOutstanding);
        System.out.println("Siswa memuaskan? " + isSatisfactory);
        System.out.println("Siswa perlu perbaikan? " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal diberikan? " + normalAccess);

        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat diberikan? " + emergencyAccess);

        boolean accessDenied = !(normalAccess || emergencyAccess);
        System.out.println("Akses ditolak? " + accessDenied);

        // Latihan 6: Cuaca
        isRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        boolean goodWeather = !isRaining && !isSnowing && (temperature > 0);
        System.out.println("Apakah cuaca bagus untuk outdoor? " + goodWeather);

        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        System.out.println("Apakah butuh payung? " + needUmbrella);

        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);
        System.out.println("Apakah jalan berbahaya? " + dangerousRoad);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        int a = 5;
        int b = 0;

        // AND short-circuit: karena b != 0 adalah false, bagian kanan tidak akan dieksekusi
        boolean expr1 = (b != 0) && (a / b > 2); // aman dari division by zero
        System.out.println("Hasil ekspresi 1 (AND): " + expr1);

        // OR short-circuit: karena b == 0 adalah true, bagian kanan tidak akan dieksekusi
        boolean expr2 = (b == 0) || (a / b > 2); // juga aman
        System.out.println("Hasil ekspresi 2 (OR): " + expr2);

        /*
         * Penjelasan:
         * - Pada expr1, karena (b != 0) == false, maka Java tidak akan cek (a / b), sehingga tidak error.
         * - Pada expr2, karena (b == 0) == true, maka (a / b) juga tidak dicek.
         */

        // Latihan 8: Short-circuit dengan method
        System.out.println("\n=== SHORT-CIRCUIT DENGAN METHOD ===");

        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // AND short-circuit: Check1 dipanggil, Check2 tidak dipanggil
        System.out.println("Hasil AND short-circuit: " + (Check1(expensiveCheck1) && Check2(expensiveCheck2)));

        // OR short-circuit: Check2 dipanggil, Check1 tidak dipanggil
        System.out.println("Hasil OR short-circuit: " + (Check2(expensiveCheck2) || Check1(expensiveCheck1)));

        // Tambahkan komentar tentang method mana yang dieksekusi:
        // Pada AND, jika Check1() return false -> Check2() tidak dipanggil
        // Pada OR, jika Check2() return true -> Check1() tidak dipanggil
    }

    // Simulasi metode yang "mahal"
    public static boolean Check1(boolean value) {
        System.out.println("Check1() dipanggil");
        return value;
    }

    public static boolean Check2(boolean value) {
        System.out.println("Check2() dipanggil");
        return value;
    }
}