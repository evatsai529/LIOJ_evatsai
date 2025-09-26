import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            int firstin = in.nextInt();

            if (firstin == 0) {
                break;
            }

            if (firstin <= 1){
                System.out.println("QQ");
                continue;
            }
            int ansa = ansfun(firstin);
            int ansb = ansfun(ansa);

            if (firstin == ansb && firstin != ansa) {
                System.out.println(ansa);
            } else {
                System.out.println("QQ");
            }
        }
    }

    static int ansfun(int n) {
        if (n <= 1) return 0;
        int sum = 1;
        int sqrt = (int) Math.sqrt(n);
        for (int i = 2; i <= sqrt; i++) {
            if (n % i == 0) {
                int other = n / i;
                if (i != other) {
                    sum += i + other;
                } else {
                    sum += i;
                }
            }
        }
        return sum;
    }
}