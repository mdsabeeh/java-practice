public class RDX_09_ch2_op_pre {
    public static void main(String[] args) {

        // precedece & associativity 
        
        int a = 6*5-34/2;
        /*
        Highest precedence gose to * & /.They are then evaluated on the basis of left to right associativity.
        = 30-34/2
        = 30-17
        = 13
         */

        int b = 60/5-34*2;
        /*
        = 12-34*2
        = 12-68
        = -56
         */

        System.out.println(a);
        System.out.println(b);

        // Quick quiz.
        //01_   x-y
        //     -----
        //       z

        int x = 2;
        int y = 4;
        int z = 6;

        int k = z/x-y;
        System.out.println(k);


    }
}
