import java.util.Scanner;
public class RDX_06_studentpercentage {
    public static void main(String[] args) {

        System.out.println("Enter all 5 subject marks");
        Scanner sc = new Scanner(System.in);

        System.out.println(" M1: ");
        float sub1 = sc.nextFloat();

        System.out.println(" English: ");
        float sub2 = sc.nextFloat();

        System.out.println(" Mechanics: ");
        float sub3 = sc.nextFloat();

        System.out.println(" Bee: ");
        float sub4 = sc.nextFloat();

        System.out.println(" Physics: ");
        float sub5 = sc.nextFloat();

        System.out.println("Enter total marks of each subject");


        System.out.println("M1 total marks :");
        float total1 = sc.nextFloat();

        System.out.println("English total marks :");
        float total2 = sc.nextFloat();

        System.out.println(" Mechanics total marks :");
        float total3 = sc.nextFloat();

        System.out.println("Bee total marks :");
        float total4 = sc.nextFloat();

        System.out.println("Physics total marks :");
        float total5 = sc.nextFloat();


        float obtained = sub1 + sub2 + sub3 + sub4 + sub5;

        float total = total1 + total2 + total3 + total4 + total5;


        float percentage = (obtained / total)*100;

        System.out.println("Total marks =" + obtained + "/" + total);



        //float percentage = (total / 500) *100;

        //System.out.println("Total marks =" + total + "/500");

        System.out.println("Percentage =" + percentage + "%");

        sc.close();
     
    }

}