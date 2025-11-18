public class ThreadBaru extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Angka: " + i);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }

    public static void main(String[] args) {
        ThreadBaru t = new ThreadBaru();
        t.start();
    }
}
