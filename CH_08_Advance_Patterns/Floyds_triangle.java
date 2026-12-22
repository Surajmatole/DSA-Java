package CH_08_Advance_Patterns;

public class Floyds_triangle {
    public static void Floyds_triangle_func(int n){
        int i,j ;
        int counter=1;
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Floyds_triangle_func(5);
    }
}
