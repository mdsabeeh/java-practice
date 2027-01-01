import java.util.Scanner;

public class RDX_13_strings {

    public static void main(String[] args) {

        //String name = "Vision";
        //System.out.println("The name is :");
        //System.out.println(name);

        //int a = 34;
        //float b = 56.98788f;

        // The printf and format both are same.
        // If we add before f .2 , .3 , .4 ...ect. In float we write .2 it take only 2 digits after point.
        //System.out.printf("The value of a is %d and the value of b is %.2f", a , b);
        //System.out.format("The value of a is %d and the value of b is %.2f", a , b);


        System.out.println("Enter the name :");
        Scanner sc = new Scanner(System.in);
        //String name = sc.next(); 
        String st = sc.nextLine();

        System.out.println(st);
        //System.out.println(name);


        sc.close();
        

    }
}