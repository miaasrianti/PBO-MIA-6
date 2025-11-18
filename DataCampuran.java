import java.util.Scanner;

public class DataCampuran {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah data: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] keterangan = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            System.out.print("Nilai: ");
            nilai[i] = sc.nextInt();
            sc.nextLine();

            keterangan[i] = nilai[i] >= 75 ? "Baik" : "Kurang";
        }

        System.out.println("\nData Campuran:");
        System.out.println("-------------------------------");
        System.out.println("No\tNama\t\tNilai\tKet");
        System.out.println("-------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.println((i+1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + keterangan[i]);
        }
    }
}

