package CH_08_Advance_Patterns;
//     *****
//    *****
//   *****
//  *****
// *****

public class Solid_Rhombus_Pattern {
    public static void Solid_Rhombus_Pattern_func(int n){
    
    int i,j;
    for(i=1;i<=n;i++){
        //spaces
        for(j=1;j<=(n-i);j++){
            System.out.print(" ");
        }

        //stars
        for(j=1;j<=n;j++){
            System.out.print("*");
        }
        System.out.println();
    }


    }
    public static void main(String[] args) {
        Solid_Rhombus_Pattern_func(5);
    }
}




// package CH_08_Advance_Patterns;
// //     *****
// //    *   *
// //   *   *
// //  *   *
// // *****

// public class Solid_Rhombus_Pattern {
//     public static void Solid_Rhombus_Pattern_func(int rows,int cols){
    
//     int i,j;
//     for(i=1;i<=rows;i++){
//         //spaces
//         for(j=1;j<=(cols-i);j++){
//             System.out.print(" ");
//         }
//         for(j=1;j<=cols;j++)
//         {
//             if (i == 1 || i == rows ||
//                 j == 1 || j == cols) {
//                 System.out.print("*");
//             }
//             else
//                 {
//                 System.out.print(" ");
//                 }
//         }
//         System.out.println();
//     }


//     }
//     public static void main(String[] args) {
//         Solid_Rhombus_Pattern_func(4,5);
//     }
// }
