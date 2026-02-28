//1. Tính S(n) = 1 + 2 + 3 + … + n. Viết chương trình nhập vào n và tính S(n).

import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao n:");
        int n = sc.nextInt();
        int S = 0;
        for (int i = 1; i <= n; i++) {
            S += i;
        }
        System.out.println("S(n) = " + S);
    }
}
