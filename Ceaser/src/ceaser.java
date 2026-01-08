import java.util.Scanner;

public class ceaser {

    public static void main(String[] args) {
        Scanner obj1 = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = obj1.nextLine();

        char[] charArray = text.toCharArray();

        for (int i = 0; i < charArray.length; i++) {
            char crtr = charArray[i];
            if (Character.isLetter(crtr)) {
                if (i % 2 == 0) {
                    if (Character.isUpperCase(crtr)) {
                        crtr = (char) ('A' + (crtr - 'A' + 2) % 26);
                    } else {
                        crtr = (char) ('a' + (crtr - 'a' + 2) % 26);
                    }
                } else {
                    if (Character.isUpperCase(crtr)) {
                        crtr = (char) ('A' + (crtr - 'A' - 3 + 26) % 26);
                    } else {
                        crtr = (char) ('a' + (crtr - 'a' - 3 + 26) % 26);
                    }
                }
            }
            charArray[i] = crtr;
        }

        String encryptedText = new String(charArray);
        System.out.println("Encrypted Text: " + encryptedText);
    }
}
