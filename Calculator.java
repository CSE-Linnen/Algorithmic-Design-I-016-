
public class Calculator {

	public static void main(String[] args) {
		//Exceptions 
		try 
		{
			float x = 10;
			float y = 0;
			
			if(y == 0)
				
				throw new DivideByZeroEXcpetion();
			
			System.out.println(x/y);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		System.out.println("Finished after error");
		//Clean up any stuff that needs to finish
		//exit program?
		
	}

}
