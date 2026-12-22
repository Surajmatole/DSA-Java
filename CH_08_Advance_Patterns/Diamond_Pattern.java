package CH_08_Advance_Patterns;
//    *
//   ***
//  *****
// *******
//  *****
//   ***
//    *
public class Diamond_Pattern {
    public static void Diamond_Pattern_func(int n){
        int i,j;
        // first half
        for(i=1;i<=n;i++){

            for(j=1;j<=(n-i);j++){
                System.out.print(" ");   //spaces
            }
            for(j=1;j<=(2*i-1);j++){
                System.out.print("*");  //stars

            }
            System.out.println();
        }

        // 2nd half
        for(i=n;i>=1;i--){

            for(j=1;j<=(n-i);j++){
                System.out.print(" ");  //spaces
            }
            for(j=1;j<=(2*i-1);j++){
                System.out.print("*");  //stars

            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Diamond_Pattern_func(4);
    }
}
