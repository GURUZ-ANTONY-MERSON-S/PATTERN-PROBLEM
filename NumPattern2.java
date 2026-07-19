import java.util.Scanner;
import java.util.Arrays;
class NumPattern2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        
        int number=sc.nextInt();
        
        for(int i=1;i<=number;i++){
            for(int j=1;j<number;j++){
                System.out.print((j*i)+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}