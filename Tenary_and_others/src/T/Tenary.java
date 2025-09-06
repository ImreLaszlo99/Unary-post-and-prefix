package T;

public class Tenary {

	public static void main(String[] args) {
		
		
		// ternary
		int a = 2;
		int b = 9;
		
		int max = a >= b ? a : b;
		int min = a <= b ? b : a;
		
		System.out.println(" min =" + min);	
		System.out.println("max =" + max);
		
		// unary prefix
		int i = 2;
		
		System.out.println("int =" +i);
		
		// ++i
		
		System.out.println("(during ++i) i = " + ++i);
		
		// --i
		
		System.out.println("(during --i) i = " + --i);
		
		// unary postfix
		
		int j = 8;
		
		System.out.println("(during ++j) j = " + j++);

		System.out.println("(during --j) j = " + j--);

	
	}
	
	
	
	
}
