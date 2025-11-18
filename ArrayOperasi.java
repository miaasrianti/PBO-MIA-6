import java.util.Arrays;
import java.util.Scanner;

public class ArrayOperasi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // b. input elemen array
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = sc.nextInt();
        }

        // c. nilai terbesar, terkecil, dan indeksnya
        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        int sum = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                idxMax = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                idxMin = i;
            }
            sum += arr[i];
        }

        System.out.println("Nilai terbesar = " + max + " pada indeks " + idxMax);
        System.out.println("Nilai terkecil = " + min + " pada indeks " + idxMin);

        // d. rata-rata
        double avg = (double) sum / n;
        System.out.println("Rata-rata = " + avg);

        // e dan f. jumlah elemen indeks ganjil dan genap
        int sumGanjil = 0, sumGenap = 0;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 1) sumGanjil += arr[i];
            else sumGenap += arr[i];
        }

        System.out.println("Jumlah elemen berindeks ganjil = " + sumGanjil);
        System.out.println("Jumlah elemen berindeks genap = " + sumGenap);

        // g. cek genap/ganjil
        System.out.println("Penjumlahan index ganjil: " + (sumGanjil % 2 == 0 ? "Genap" : "Ganjil"));
        System.out.println("Penjumlahan index genap: " + (sumGenap % 2 == 0 ? "Genap" : "Ganjil"));

        // h. sort array
        Arrays.sort(arr);
        System.out.println("Array terurut: " + Arrays.toString(arr));
    }
}
