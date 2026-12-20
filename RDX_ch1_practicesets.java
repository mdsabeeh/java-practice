import java.util.Scanner;

public class RDX_ch1_practicesets {
    public static void main(String[] args) {

        // Qestion no 1
        // write a programe to sum of three numbers in java.


        //int a = 5;
        //int b = 6;
        //int c = 7;

        //int sum = a + b + c;
        //System.out.println(sum);


        //Qestion no 2 
        //write a programe to calcute CGPA using marks of three subjects (out of 100) 

        //System.out.println("Enter your subject marks");
        //Scanner sc = new Scanner(System.in);

        //float sub1 = sc.nextFloat();
        //float sub2 = sc.nextFloat();
        //float sub3 = sc.nextFloat();
        
        //float CGPA = (sub1 + sub2 + sub3)/30;
        //System.out.println(CGPA);


        //Question no 3
        //write the java programe which ask user to enter his/her name and gets them to Hello <name> have a good day.

        //System.out.println("Enter your name");
        //Scanner sc = new Scanner(System.in);

        //String name = sc.next();
        //String name = sc.nextLine();

        //System.out.println("Hello " + name +" have a good day");

        //Question no 4
        //write a java programe to convert kilometer to mile.


        //System.out.println("Enter your distance in kilometer");
        //Scanner sc = new Scanner(System.in);

        //double km = sc.nextDouble();
        //double miles = km * 0.621371;

        //System.out.println("Distance into mile = " + miles );

        //Question no 5
        //write a java programe to checke weather a number enterd by the user is integer or not.


        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);

        boolean b1 = sc.hasNextInt();

        System.out.println(b1);
        
        
        sc.close();
        
    }

    

}
