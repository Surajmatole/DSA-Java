package CH_08_Advance_Patterns;

public class Inverted_half_pyramid_with_numbers {

    public static void Inverted_half_pyramid_with_numbers_func(int n){
        int i,j;
        for(i=1;i<=n;i++){
            for(j=1;j<=n-i+1;j++){
                System.out.print(j);
                
                
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Inverted_half_pyramid_with_numbers_func(5);
    }
}
