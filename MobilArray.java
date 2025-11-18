public class MobilArray {
    public static void main(String[] args) {

        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                System.out.println("Suzuki ditemukan pada indeks: " + i);
                mobil[i] = "Toyota";  // contoh penggantian nilai
                break;
            }
        }

        System.out.println("Array mobil sekarang: ");
        System.out.println(java.util.Arrays.toString(mobil));
    }
}
