import java.util.Scanner;

public class TestMain {
    public static void main(String[] args){


        Scanner input = new Scanner(System.in);

        System.out.println("Enter in length:");
        int length = input.nextInt();
        System.out.println("Enter in number of photos");
        int numphoto = input.nextInt();

        for (int i=0; i < numphoto; i++) {
            System.out.println("Enter the width and height of the photo: " + (i + 1) + ":");
            int width = input.nextInt();
            int height = input.nextInt();

            Photo obj1 = new Photo(width, height);
            obj1.compare(length);
        }

        input.close();

    }
}
