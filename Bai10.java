import java.util.Scanner;

public class Bai10 {
    public void VongLap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n:");
        int n = sc.nextInt();
        System.out.println("Nhap vao so x:");
        int x = sc.nextInt();
        int S = 1;
        for (int i = 1; i <= n; i++) {
            S *= x;
        }
        System.out.println("T(x,n) = " + S);
    }
    public void mathPow(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so n:");
        int n = sc.nextInt();
        System.out.println("Nhap vao so x:");
        int x = sc.nextInt();
        double T = Math.pow(x,n);
        System.out.println(T);
    }
    static void main(String[] args) {
        Bai10 b = new Bai10();
//        b.VongLap();
        b.mathPow();
    }
}

