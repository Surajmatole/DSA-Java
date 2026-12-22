package CH_08_Advance_Patterns;
// * * * * * 
// *       * 
// *       * 
// * * * * *
public class HollowRectangle {
    public static void HollowRectanglefunc(int rows,int cols){
        

        for(int i=1;i<=rows;i++)
        {
            for(int j=1;j<=cols;j++)
            {
                if (i == 1 || i == rows ||
                    j == 1 || j == cols) {
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }

                
            }
             System.out.println();

            
        }
    }
    public static void main(String[] args) {
        HollowRectanglefunc(5,5);
    }
}

