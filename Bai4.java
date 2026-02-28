//Tinh S(n) = 1/2 + 1/4 + ... + 1/2n

import java.util.Scanner;

public class Bai4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = sc.nextInt();
        double S = 0;
        for (int i = 1; i <= n; i++) {
            S += 1.0/(2*i);
        }
        System.out.println("S(n) = " + S);
    }
}
