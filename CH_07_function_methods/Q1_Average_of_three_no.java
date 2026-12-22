package CH_07_function_methods;

import java.util.Scanner;

public class Q1_Average_of_three_no {
    public static double average_three_number(double a,double b,double c){
    
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // double average;
        System.out.println("Enter num 1 :");
        double num1=sc.nextDouble();
        System.out.println("Enter num 2 :");
        double num2=sc.nextDouble();
        System.out.println("Enter num 3 :");
        double num3=sc.nextDouble();
        
        System.out.println("Average: " + average_three_number(num1, num2, num3));
        
    }
}








