import java.util.Scanner;

public class Testmain {
    public static void main (String[] args) {
        SwitchEX obj1=new SwitchEX();

        System.out.println("Enter a character");
        Scanner scan=new Scanner(System.in);
        char n=scan.next().charAt(0);
        switch(n){
            case 'm':obj1.monday();
            break;
            case 't':obj1.tuesday();
            break;
            case 'w':obj1.wednesday();
            break;
            default:System.out.println("Option not applicable");

        }
        //conditional operator
        int x=3;
         int y=(x==1)?1: 3;
         System.out.println(y);

    }
}
