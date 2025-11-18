public class ArrayInteger {
    public static void main(String[] args) {

        // Variasi 1: deklarasi + inisialisasi langsung
        int[] a = {1, 2, 3, 4};

        // Variasi 2: deklarasi + new lalu isi
        int[] b = new int[4];
        b[0] = 10; b[1] = 20; b[2] = 30; b[3] = 40;

        // Variasi 3: gaya kedua (tanda [] setelah variabel)
        int c[] = new int[]{100, 200, 300};

        System.out.println("Array A = ");
        System.out.println(java.util.Arrays.toString(a));

        System.out.println("Array B = ");
        System.out.println(java.util.Arrays.toString(b));

        System.out.println("Array C = ");
        System.out.println(java.util.Arrays.toString(c));
    }
}

