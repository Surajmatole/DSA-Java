
// Q.1_pattern
// *
// **
// ***
// ****


public class pattern_01 {


//   public static void main(String[] args) {
//     int i, j;

//     for(i = 1; i <= 4; i++) {
//         for(j = 1; j <= i; j++) {
//             System.out.print("*");
//         }
//         System.out.println();
//     }
// }

// Q.2_pattern

// ****
// ***
// **
// *      

// public static void main(String[] args) {
//    int i,j,n=4;
//    for(i=1;i<=n;i++){
//       for(j=1;(j<=n-i+1);j++){                // we use this formula (n-i+1)   
//          System.out.print("*");               //  it will decrese count or pattern by 1 
//       }
//       System.out.println();
//    }
// }
// }

// Q.3_pattern

// 1
// 23
// 456
// 78910

// public static void main(String[] args) {
//    int i,j,n=4;
//    int num=1;
//    for(i=1;i<=n;i++){
//       for(j=1;j<=i;j++){
//          System.out.print(num);
//          num++;

//       }
//    System.out.println();
   
//    }
// }
// }


// Q.3_pattern

// 1
// 12
// 123
// 1234

// public static void main(String[] args) {
//    int i,j,n=4;
//    for(i=1;i<=n;i++){
//       for(j=1;j<=i;j++){
//          System.out.print(j);
            

//       }
//    System.out.println();
   
//    }
// }
// }


// Q.4_pattern

// A
// BC
// DEF
// GHIJ

// public static void main(String[] args) {
//    int i,j,n=4;
   
//    for(i=1;i<=n;i++){
//       char ch ='A';
//       for(j=1;j<=i;j++){
//          System.out.print(ch);
//          ch++;
         
//       }
//       System.out.println();
//       ch++;
      
//    }
// }}


// Q._pattern

// *****
// *   *
// *   *
// *****


// public class HollowRectangle {
//     public static void main(String[] args) {

//         int rows = 4;
//         int cols = 5;

//         for (int i = 1; i <= rows; i++) {
//             for (int j = 1; j <= cols; j++) {

//                 if (i == 1 || i == rows ||
//                     j == 1 || j == cols) {

//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
//    }}



// Q._pattern

//     *
//    **
//   ***
//  ****
public static void main(String[] args) {
   int i,j,n=4;
   for(i=1;i<=n;i++){

      for(j=1;(j<=n-i);j++){                // we use this formula (n-i+1)   
         System.out.print(" ");               //  it will decrese count or pattern by 1 
      }
      for(j=1;(j<=i);j++){                // we use this formula (n-i+1)   
         System.out.print("*");               //  it will decrese count or pattern by 1 
      }
      System.out.println();
   }
}
}




