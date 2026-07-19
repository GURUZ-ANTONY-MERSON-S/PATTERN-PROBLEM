import java.util.Scanner;
import java.util.Arrays;

class InvertedLeft {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int number=sc.nextInt();

		for(int i=1; i<=number; i++) {
			for(int j=i; j<=number; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();

	}
}