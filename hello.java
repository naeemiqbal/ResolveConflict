

public class Hello{

	public static void main(String[] args){
		if (args == null || args.length() == 0)
			sayHello();
		else
			sayHello(args[0]);	
	}
	
	static String Hello(){
		return "Hello  good old World! \nThe time is " + new java.util.Date();	
	}
		
	static String Hello(String name){
		return "Hello " + name + "!";
	}
	
	
}