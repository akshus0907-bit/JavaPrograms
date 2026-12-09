/* E-commerce Shopping Cart

Create a ShoppingCart class.

Requirements:
1. Maintain a private product quantity.
2. Create addProduct(int quantity).
3. Create removeProduct(int quantity).
4. Create getQuantity().
5. Quantity should never become negative.
6. External classes should not directly modify quantity.*/

import java.util.*;
class Shopping{
	int quantity=0;
	
	public void  addProduct(int quantity){
		if(quantity>0){
		this.quantity=quantity+this.quantity;
		}
		else{
			System.out.println("invalid quentity");
		}
	}
	public  void removeProduct(int quantity){
		if(quantity>0&&quantity<this.quantity){
		this.quantity=quantity-this.quantity;
	}
	else{
		System.out.println("invalid ");
	}
	
	
}
public int getQuantity(){
	return quantity;
}
}

public class  ShoppinApp{
	public static void main(String[]args){
		Shopping s=new Shopping();
		s.addProduct(5);
		s.addProduct(3);
		s.removeProduct(3);
		s.removeProduct(10);
		
		System.out.println(s.getQuantity());
	}
}
