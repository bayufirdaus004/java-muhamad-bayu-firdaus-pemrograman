import java.util.Scanner;

public class PenghitungNilai {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double kehadiran, realisasi;
        double tugas, uts, uas;
        double bobotKehadiran, bobotTugas, bobotUTS, bobotUAS, total;

        // Input
        System.out.print("Masukkan jumlah kehadiran kamu: ");
        kehadiran = input.nextDouble();

        System.out.print("Masukkan jumlah realisasi pertemuan: ");
        realisasi = input.nextDouble();

        System.out.print("Masukkan nilai tugas: ");
        tugas = input.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        uts = input.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        uas = input.nextDouble();

        // Perhitungan
        bobotKehadiran = (kehadiran / realisasi) * 10;
        bobotTugas = tugas * 20 / 100;
        bobotUTS = uts * 30 / 100;
        bobotUAS = uas * 40 / 100;

        total = bobotKehadiran + bobotTugas + bobotUTS + bobotUAS;

        // Output
        System.out.println("\n=== HASIL ===");
        System.out.println("Bobot Kehadiran : " + bobotKehadiran);
        System.out.println("Bobot Tugas     : " + bobotTugas);
        System.out.println("Bobot UTS       : " + bobotUTS);
        System.out.println("Bobot UAS       : " + bobotUAS);
        System.out.println("Total Nilai     : " + total);
    }
}