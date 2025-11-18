import java.util.Scanner;

public class RataRataBilangan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bilangan: ");
        int n = sc.nextInt();

        int[] data = new int[n];

        int sumGanjil = 0, sumGenap = 0;
        int countGanjil = 0, countGenap = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Bilangan ke-" + i + ": ");
            data[i] = sc.nextInt();

            if (data[i] % 2 == 0) {
                sumGenap += data[i];
                countGenap++;
            } else {
                sumGanjil += data[i];
                countGanjil++;
            }
        }

        System.out.println("\nRata-rata bilangan genap = " +
                (countGenap > 0 ? (double) sumGenap / countGenap : 0));

        System.out.println("Rata-rata bilangan ganjil = " +
                (countGanjil > 0 ? (double) sumGanjil / countGanjil : 0));
    }
}
