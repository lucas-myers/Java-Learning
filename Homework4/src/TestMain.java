import java.util.Scanner;

public class TestMain {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        CalculateIsbn obj1 = new CalculateIsbn();

        System.out.print("Enter the first 9 digits of an ISBN: ");
        String isbnInput = input.next();

        String isbn10 = obj1.isbn(isbnInput);

        System.out.println("The ISBN-10 number is " + isbn10);
    }

}
