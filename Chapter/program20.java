package Chapter;



public class program20{

	 public void printSeries() {
	     System.out.println("Series from 1 to 10:");
	     for (int i = 1; i <= 10; i++) {
	         System.out.print(i + " ");
	     }
	     System.out.println(); 
	 }
	 public static void main(String[] args) {
	     
	     program20 series = new program20();
	     
	   
	     series.printSeries();
	 }
}