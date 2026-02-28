import java.util.Scanner;

public class Bai8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n: ");
        int n = sc.nextInt();
        double S = 0;
        for (int i = 1; i <= n; i++) {
            S += (double)(2*i +1)/(2*i +2);
        }
        System.out.println("S(n) = " + S);
    }
}
