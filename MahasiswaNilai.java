import java.util.Scanner;

public class MahasiswaNilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int m = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[m];
        int[] nilai = new int[m];
        String[] status = new String[m];

        for (int i = 0; i < m; i++) {
            System.out.print("Nama mahasiswa ke-" + (i+1) + ": ");
            nama[i] = sc.nextLine();
            System.out.print("Nilai: ");
            nilai[i] = sc.nextInt();
            sc.nextLine();

            status[i] = nilai[i] >= 50 ? "Lulus" : "Tidak Lulus";
        }

        System.out.println("\nDaftar Nilai Mahasiswa");
        System.out.println("--------------------------------");
        System.out.println("No\tNama\t\tNilai\tStatus");
        System.out.println("--------------------------------");

        for (int i = 0; i < m; i++) {
            System.out.println((i+1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]);
        }
    }
}
