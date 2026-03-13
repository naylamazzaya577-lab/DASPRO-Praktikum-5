package minggu5;

import java.util.Scanner;

public class MainFaktorial_21 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = sc.nextInt();

        Faktorial_21 fk = new Faktorial_21();

        System.out.println("Hasil Faktorial Brute Force = " + fk.faktorialBF(n));
        System.out.println("Hasil Faktorial Divide Conquer = " + fk.faktorialDC(n));
    }
}
