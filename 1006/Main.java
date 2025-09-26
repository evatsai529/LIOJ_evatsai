import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception  {
        Scanner scanner = new Scanner(System.in);
        int totalSets = Integer.parseInt(scanner.nextLine());
        int fullTables = Integer.parseInt(scanner.nextLine());
        int[] tableNos = new int[fullTables];
        for (int i = 0; i < fullTables; i++) {
            tableNos[i] = scanner.nextInt();
        }
        boolean alreadySit = false;
        int canSit = 0;
        for (int i = 1; i < totalSets; i++) {
            if(i % 2 == 1) {
                for (int j = i + 1; j <= i + 2; j++) {
                    alreadySit = false;
                    if(j <= totalSets) {
                        for (int table = 0; table < tableNos.length; table++) {
                            if(i == tableNos[table] || j == tableNos[table]) {
                                alreadySit = true;
                                break;
                            }
                        }
                        if(!alreadySit) {
                            canSit++;
                        }
                    }
                }
            } else if (i % 2 == 0 && i + 2 <= totalSets) {
                int j = i + 2;
                alreadySit = false;
                for (int table = 0; table < tableNos.length; table++) {
                    if(i == tableNos[table] || j == tableNos[table]) {
                        alreadySit = true;
                        break;
                    }
                }
                if(!alreadySit) {
                    canSit++;
                }
            }
        }
        System.out.println(canSit);
    }
}