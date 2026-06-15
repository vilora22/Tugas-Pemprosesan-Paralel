import java.util.Random;

public class PenjumlahanArray {
    private static final int UKURAN = 500_000_000;
    private static int[] array = new int[UKURAN];

    private static long hasilThread1 = 0;
    private static long hasilThread2 = 0;

    public static void main(String[] args) throws InterruptedException {
        Random rand = new Random();
        for (int i = 0; i < UKURAN; i++) {
            array[i] = rand.nextInt(10);
        }

        long mulaiSerial = System.currentTimeMillis();
        
        long totalSerial = 0;
        for (int i = 0; i < UKURAN; i++) {
            totalSerial += array[i]; 
        }
        
        long selesaiSerial = System.currentTimeMillis(); 
        long waktuSerial = selesaiSerial - mulaiSerial; 

        System.out.println("=== HASIL EKSEKUSI SERIAL ===");
        System.out.println("Total Penjumlahan : " + totalSerial);
        System.out.println("Waktu Eksekusi    : " + waktuSerial + " ms\n");

        
        long mulaiParalel = System.currentTimeMillis(); 

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < UKURAN / 2; i++) {
                hasilThread1 += array[i];
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = UKURAN / 2; i < UKURAN; i++) {
                hasilThread2 += array[i];
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        long totalParalel = hasilThread1 + hasilThread2;
        
        long selesaiParalel = System.currentTimeMillis(); 
        long waktuParalel = selesaiParalel - mulaiParalel;

        System.out.println("=== HASIL EKSEKUSI PARALEL ===");
        System.out.println("Total Penjumlahan : " + totalParalel);
        System.out.println("Waktu Eksekusi    : " + waktuParalel + " ms\n");
        System.out.println("Kesimpulan: Metode paralel lebih cepat " + (waktuSerial - waktuParalel) + " ms.");
    }
}