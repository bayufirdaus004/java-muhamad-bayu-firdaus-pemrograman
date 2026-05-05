import java.util.Scanner;

public class PercabanganFlowchart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nilai;

        System.out.print("Masukkan nilai: ");
        nilai = input.nextInt();

        // S1
        if (nilai >= 75) {
            System.out.println("Anda LULUS");

            // kondisi di dalam (nested IF)
            if (nilai >= 90) {
                System.out.println("Grade A");
            } else if (nilai >= 80) {
                System.out.println("Grade B");
            } else {
                System.out.println("Grade C");
            }

        } else { // ELSE utama
            System.out.println("Anda TIDAK LULUS");

            // cabang lain (S2, S3)
            if (nilai >= 60) {
                System.out.println("Perlu perbaikan");
            } else {
                System.out.println("Harus mengulang");
            }
        }

        // S4 (akhir)
        System.out.println("Program selesai");
    }
}