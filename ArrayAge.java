import java.util.Scanner;

public class ArrayAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah orang: ");
        int n = sc.nextInt();

        int[] tahunLahir = new int[n];
        int[] usia = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Tahun lahir orang ke-" + (i+1) + ": ");
            tahunLahir[i] = sc.nextInt();
            usia[i] = 2025 - tahunLahir[i];
        }

        System.out.println("\nData Usia:");
        for (int i = 0; i < n; i++) {
            System.out.println("Orang ke-" + (i+1) + " usia = " + usia[i]);
        }
    }
}
