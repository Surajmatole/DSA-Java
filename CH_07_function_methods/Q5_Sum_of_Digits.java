package CH_07_function_methods;

import java.util.Scanner;

public class Q5_Sum_of_Digits {



    public static int SumOfDigit(int n){
        int sum=0;
        int lastdigit;
        while (n>0) {
            lastdigit=n%10;
            sum=sum+lastdigit;
            n=n/10;
        }
        return sum; 
        }


        public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        System.out.println(SumOfDigit(n));
    }

    }

