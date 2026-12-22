package CH_08_Advance_Patterns;

public class Inverted_Roated_half_pyramid {
    public static void Inverted_Roated_half_pyramid_func( int n){
    int i,j;
    
    for(i =1;i<=n;i++){

        for(j=1;j<=n-i;j++){
        System.out.print(" ");
        }
        for(j=1;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
    }

    }


    public static void main(String args[]){
Inverted_Roated_half_pyramid_func(4);
    }
}
