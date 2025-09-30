package Chapter;

public class program22 {

	public program22() {
		System.out.println("I am in default constructor");
	}
	
	public program22(int a) {
		System.out.println("I am in parameterized constructor");
		System.out.println("Value of a is:"+a);
		                   
	}
	public program22(int a,int b) {
		System.out.println("Value of a is:"+a+" "+b);
		
	}
	public static void main(String[] args) {
		program22 a=new program22();
		program22 b=new program22(10);
		program22 c=new program22(11,12);
	}

}
