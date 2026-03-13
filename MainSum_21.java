package minggu5;

import java.util.Scanner;

public class MainSum_21{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bulan: ");
        int elm = sc.nextInt();

        Sum_21 sm = new Sum_21 (elm);

        for (int i = 0; i < sm.elemen; i++) {
            System.out.print("Masukkan keuntungan bulan ke-" + (i + 1) + " : ");
            sm.keuntungan[i] = sc.nextDouble();
        }

        System.out.println("Total keuntungan (Brute Force) : "
                + sm.totalBF(sm.keuntungan));

        System.out.println("Total keuntungan (Divide Conquer) : "
                + sm.totalDC(sm.keuntungan, 0, sm.elemen - 1));
    }
}