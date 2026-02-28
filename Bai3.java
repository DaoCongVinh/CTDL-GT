//Tinh S(n) = 1 + 1/2 + 1/3 + ... + 1/n

import java.util.Scanner;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n");
        int n = sc.nextInt();
        double S = 0;
        for (int i = 1; i <= n ; i++) {
            S += 1.0/i;
        }
        System.out.println("S(n) : " + S);
    }
}
