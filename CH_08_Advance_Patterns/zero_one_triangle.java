package CH_08_Advance_Patterns;

public class zero_one_triangle {
    public static void zero_one_triangle_func(int n){
        int i,j;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print(1);  // when addition = even 
                }
                else{
                    System.out.print(0);  // when addition = odd
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        zero_one_triangle_func(5);
    }
}
