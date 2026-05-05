import java.util.Scanner;

public class kehadiran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] nama = new String[100];
        String[] hadir = new String[100];
        int jumlah = 0;
        int pilihan;

        do {
            System.out.println("\n=== MENU KEHADIRAN ===");
            System.out.println("1. Input Kehadiran");
            System.out.println("2. Cetak Kehadiran");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang enter

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jumlah mahasiswa: ");
                    jumlah = input.nextInt();
                    input.nextLine();

                    for (int i = 0; i < jumlah; i++) {
                        System.out.print("Nama mahasiswa ke-" + (i + 1) + ": ");
                        nama[i] = input.nextLine();

                        System.out.print("Status (Hadir/Tidak): ");
                        hadir[i] = input.nextLine();
                    }
                    break;

                case 2:
                    System.out.println("\n=== DATA KEHADIRAN ===");
                    for (int i = 0; i < jumlah; i++) {
                        System.out.println((i + 1) + ". " + nama[i] + " - " + hadir[i]);
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 3);

        input.close();
    }
}