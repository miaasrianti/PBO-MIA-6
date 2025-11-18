import java.util.Scanner;

public class ThreadBanyak extends Thread {

    private int nomor;

    public ThreadBanyak(int nomor) {
        this.nomor = nomor;
    }

    @Override
    public void run() {
        System.out.println("Thread " + nomor + " berjalan.");
        try {
            Thread.sleep(500);
        } catch (Exception e) {}
        System.out.println("Thread " + nomor + " selesai.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            ThreadBanyak t = new ThreadBanyak(i);
            t.start();
        }
    }
}
