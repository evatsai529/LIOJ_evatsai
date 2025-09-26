import java.util.Scanner;
import java.math.BigInteger;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int M = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < M; i++) {
            String[] parts = scanner.nextLine().trim().split("\\s+");
            BigInteger A = new BigInteger(parts[0]);
            BigInteger B = new BigInteger(parts[1]);
            int K = Integer.parseInt(parts[2]);

            String result;

            if (A.equals(B)) {
                result = "DRAW";
            } else if (K == 1) {
                result = (A.compareTo(B) > 0) ? "A" : "B";
            } else if (K == -1) {
                result = (A.compareTo(B) < 0) ? "A" : "B";
            } else {
                result = "DRAW";
            }

            System.out.println(result);
        }

        scanner.close();
    }

}
