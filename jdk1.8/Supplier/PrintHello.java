//print hello world using supplayer

import java.util.function.*;
public class PrintHello{
	public static void main(String[]args){
		Supplier<String>s=new Supplier<String>(){
			public String get(){
				return "Hello World";
			}
		};
		System.out.println(s.get());
	}
}