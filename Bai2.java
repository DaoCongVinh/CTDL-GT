//2. Tính S(n) = 1^2 + 2^2 + 3^2 + … + n^2.

import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = sc.nextInt();
        int S = 0;
        for (int i = 0; i <= n; i++) {
            S += i*i;
        }
        System.out.println("S(n): " + S);
    }
}
