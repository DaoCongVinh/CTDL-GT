import java.util.Scanner;

public class Bai5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = sc.nextInt();
        double S = 0;
        for (int i = 1; i <= n; i++) {
            S += 1.0/(2*i + 1);
        }
        System.out.println("S(n) = " + S);
    }
}
