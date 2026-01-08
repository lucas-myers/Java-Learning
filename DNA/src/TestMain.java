import java.util.Scanner;

public class TestMain {
    public static void main(String[] args) {
        Scanner obj1 = new Scanner(System.in);
        System.out.print("Enter DNA sequence: ");
        String dna = obj1.nextLine();

        TestMain obj2 = new TestMain();
        String result = obj2.getPair(dna);

        System.out.println("Complementary DNA: " + result);
    }

    public String getPair(String dna){
        StringBuilder pair = new StringBuilder();

        for(int i = 0; i < dna.length(); i++){
            char base = dna.charAt(i);
            switch (base){
                case 'A': pair.append('T'); break;
                case 'T': pair.append('A'); break;
                case 'C': pair.append('G'); break;
                case 'G': pair.append('C'); break;
                default: pair.append(base);
            }
        }
        return pair.toString();
    }

}
