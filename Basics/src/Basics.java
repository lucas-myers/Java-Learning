import java.util.Scanner;

public class Basics {
    void basicmethods() {


        double c = 1.2;
        float b = 3;
        double d = c * b;
        System.out.println("The double value is " + d + " " + "and the value of b is " + b);
        Scanner obj2 = new Scanner(System.in);
        System.out.println("Enter a double value");
        double a = obj2.nextDouble();
        System.out.println(a);

        System.out.println("Enter your name");
        String s = obj2.next();
        System.out.println(s);

        System.out.println(System.currentTimeMillis());
            int j=1;
            j++; //print j and increment j in memory
        System.out.println(j);
            j++; //
            ++j; // increment j and print it
    }
}
