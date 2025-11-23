public class OwnException 
{
    	public static void main(String[] args) 
		{
        	try 
			{
         		int number = -5; // Example number
          	  	if (number < 0) 
				{
                	throw new Exception("Negative numbers are not allowed."); // Custom exception message
            	}
            	System.out.println("Number is valid: " + number);
        	} 
			catch (Exception e) 
			{
         	   	System.out.println("Caught Exception: " + e.getMessage());
        	}
   	 	}
}