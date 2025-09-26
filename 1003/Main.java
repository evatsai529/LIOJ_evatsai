import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // String allText = "";
        //String subText = "";
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        //System.out.println();
        int a =in.nextInt();
        String[] strs =new String[a];
        for (int i =0 ; i<a; i++){
            strs[i]=in.next();
            //allText += strs[i];
            sb1.append(strs[i]);
        }

        //System.out.println();
        int b =in.nextInt();
        int[] ints =new int[b];
        for (int i =0 ; i<b; i++){
            ints[i]=in.nextInt();
            //subText = subText + allText.substring(ints[i]);
            sb2.append(sb1.charAt(ints[i]-1));
        }

        System.out.println(sb2);
    }
}