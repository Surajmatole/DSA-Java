package CH_07_function_methods;
// Question 4 : READ & CODE EXERCISE
// Search about(Google) & use the following methods of the Math class in Java:
// a. Math.min( )
// b. Math.max( )
// c. Math.sqrt( )
// d. Math.pow( )
// e. Math.avg( )
// f. Math.abs( )
public class Q4_Math_Methods {
    public static void main(String[] args) {
        int a=2,b=5;
        System.out.println("Min : "+ Math.min(a, b));
        System.out.println("Max : "+ Math.max(a, b));
        System.out.println("Pow : "+ Math.pow(a, 2));
        System.out.println("Sqrt : "+ Math.sqrt(25));
        System.out.println("Abs : "+ Math.abs(-8));

        int avg = (a+b)/2;
        System.out.println(avg);



    }
}
