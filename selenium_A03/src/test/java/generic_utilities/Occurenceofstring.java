package generic_utilities;

import java.util.Scanner;

public class Occurenceofstring {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a word: ");
        String s = scanner.nextLine();
        
        scanner.close();

        char[] ch = s.toCharArray();
        boolean[] b = new boolean[s.length()];

        System.out.println("\nCharacter Occurrences:");
        for (int i = 0; i < ch.length; i++) {
            if (b[i]) continue;
            int c = 1;
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    c++;
                    b[j] = true;
                }
            }
            System.out.println(ch[i] + " : " + c);
        }
    }
}


