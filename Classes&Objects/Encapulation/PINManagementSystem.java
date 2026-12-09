/*ATM PIN Management System**



Create an `ATM` class.



Requirements:

- Declare PIN as private.
- Create a method to change the PIN.
- PIN must contain exactly 4 digits.
- Verify the old PIN before changing it.
- Do not provide a getter that exposes the PIN.explain this dont give code only simple give the output*/
import java.util.*;
class PIN{
	private String pin="1234";
	
	
	public  void checkpin(String newpin,String oldpin){
		boolean valid=true;
		if(newpin.length()!=4){
			valid=false;
			
			
		}
		else{
			for(int i=0;i<newpin.length();i++){
			 if(newpin.charAt(i)<'0' || newpin.charAt(i)>'9'){
				 valid =false;
				 break;
			 }
		}
		
	}
	if(pin.equals(oldpin)){
		if(valid){
			pin=newpin;
			System.out.println("pin cnages sucessfully");
		}
		else{
			System.out.println("new pin must conatin exctly 4 digit");
		}
	}
	else{
		System.out.println("incorrect old pin");
	}
	}
}
	
public class PINManagementSystem{
	public static void  main(String[]args){
		Scanner in=new Scanner(System.in);
		System.out.println("enter old pin");
		String oldpin=in.nextLine();
		
		System.out.println("enter new pin");
		String newpin=in.nextLine();
		
		PIN p=new PIN();
		
		p.checkpin(newpin,oldpin);
		
	}

}