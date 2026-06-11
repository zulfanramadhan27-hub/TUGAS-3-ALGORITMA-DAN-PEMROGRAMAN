import java.util.Scanner;

public class HitungGajiKaryawan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Deklarasi Array untuk Gaji Pokok dan Persentase Lembur
        double[] arrayGaji = {5000000, 6500000, 9500000};
        int[] arrayLembur = {30, 32, 34, 36, 38};

        // 2. Input Data Golongan dan Jam Lembur
        System.out.print("Masukkan Golongan (A/B/C) : ");
        String golongan = input.nextLine().toUpperCase();

        System.out.print("Masukkan Jumlah Jam Lembur: ");
        int jamLembur = input.nextInt();

        // 3. Logika IF untuk menentukan index Array Gaji
        int indexGolongan = -1;
        if (golongan.equals("A")) {
            indexGolongan = 0;
        } else if (golongan.equals("B")) {
            indexGolongan = 1;
        } else if (golongan.equals("C")) {
            indexGolongan = 2;
        } else {
            System.out.println("Error: Golongan tidak valid! Program dihentikan.");
            return; // Menghentikan program jika golongan salah
        }

        // Mengambil nilai Gaji Pokok dari Array sesuai index
        double gajiPokok = arrayGaji[indexGolongan];

        // 4. Logika IF untuk menentukan index Array Lembur
        double gajiLembur = 0;
        if (jamLembur > 0) {
            int indexLembur = 0;
            
            if (jamLembur == 1) {
                indexLembur = 0;
            } else if (jamLembur == 2) {
                indexLembur = 1;
            } else if (jamLembur == 3) {
                indexLembur = 2;
            } else if (jamLembur == 4) {
                indexLembur = 3;
            } else if (jamLembur >= 5) {
                indexLembur = 4;
            }

            // Menghitung gaji lembur menggunakan Operator Aritmatika (+, *, /)
            double persentase = arrayLembur[indexLembur] / 100.0;
            gajiLembur = gajiPokok * persentase;
        }

        // Menghitung total gaji
        double totalGaji = gajiPokok + gajiLembur;

        // 5. Menampilkan Output
        System.out.println("\n=======================================");
        System.out.println("          RINCIAN GAJI KARYAWAN        ");
        System.out.println("=======================================");
        System.out.println("Golongan       : " + golongan);
        System.out.printf("Gaji Pokok     : Rp %,.0f\n", gajiPokok);
        System.out.println("Waktu Lembur   : " + jamLembur + " Jam");
        System.out.printf("Uang Lembur    : Rp %,.0f\n", gajiLembur);
        System.out.println("--------------------------------------- +");
        System.out.printf("Total Gaji     : Rp %,.0f\n", totalGaji);
        System.out.println("=======================================");

        input.close();
    }
}