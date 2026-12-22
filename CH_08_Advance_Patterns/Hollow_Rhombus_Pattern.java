package CH_08_Advance_Patterns;
// //     *****
// //    *   *
// //   *   *
// //  *   *
// // *****
public class Hollow_Rhombus_Pattern {
    public static void Hollow_Rhombus_Pattern_func(int n){
    
    int i,j;
    for(i=1;i<=n;i++){
        //spaces
        for(j=1;j<=(n-i);j++){
            System.out.print(" ");
        }
        for(j=1;j<=n;j++)
        {
            if (i == 1 || i == n ||
                j == 1 || j == n) {
                System.out.print("*");
            }
            else
                {
                System.out.print(" ");
                }
        }
        System.out.println();
    }


    }
    public static void main(String[] args) {
        Hollow_Rhombus_Pattern_func(5);
    }
}


