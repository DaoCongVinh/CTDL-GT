//Tính T(n) = 1 𝑥 2 𝑥 3 𝑥 … . 𝑥 𝑛.

import java.util.Scanner;

public class Bai9 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n:");
        int n = sc.nextInt();
        int S = 1;
        for (int i = 1; i <= n; i++) {
            S *= i;
        }
        System.out.println("T(n) = " + S);
    }
}
