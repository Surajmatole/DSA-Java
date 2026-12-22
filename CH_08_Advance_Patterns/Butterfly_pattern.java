package CH_08_Advance_Patterns;
// *      *
// **    **
// ***  ***
// ********
// ********
// ***  ***
// **    **
// *      *
public class Butterfly_pattern {
    public static void Butterfly_pattern_func(int n){
        int i,j;
        // 1st half

        for(i=1;i<=n;i++){
            //stars
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            // spaces
            for(j=1;j<=(2*(n-i));j++)
            {
                System.out.print(" ");
            }
            //stars
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        //2nd half
        for(i=n;i>=1;i--){
            //starts
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            // spaces
            for(j=1;j<=(2*(n-i));j++)
            {
                System.out.print(" ");
            }
            for(j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Butterfly_pattern_func(4);
    }
}
