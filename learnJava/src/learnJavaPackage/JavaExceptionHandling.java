package learnJavaPackage;

public class JavaExceptionHandling {

	public static void main(String[] args) {
		/*try {
		exceptionHandlingDemo();
		}
		
		catch(Exception exp) {
		
		}*/
		
		exceptionHandlingDemo();
		
	}
	
private static void exceptionHandlingDemo() throws ArithmeticException{		
		//int i = 1/0;
		throw new ArithmeticException("I am here");
	}
}
