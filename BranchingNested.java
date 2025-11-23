import java.util.Scanner;

public class BranchingNested {

	public static void main(String[] args) {
		Scanner k = new Scanner(System.in);
		System.out.println("Give me 3 numbers: ");
		int a = k.nextInt();
		int b = k.nextInt();
		int c = k.nextInt();
		System.out.println(a + " " + b + " " + c);
		
		if(a == b)
		{
			System.out.println("A is equal to B");
		}
		else if(a == c)
		{
			System.out.println("A is equal to C but not B");
		}
		else
		{
			System.out.println("A is not equal to B or C");
		}
		
//		if(a == 5) 
//			System.out.println("A is 5");
//		
//		System.out.println("A is something");
//		
//		if(a == b)
//		{
//			System.out.println("A is equal to B");
//			if(b == c)
//			{
//				System.out.println("B is equal to C");
//			}
//			else
//			{
//				System.out.println("B is not equal to C");
//			}
//		}
	}

}
