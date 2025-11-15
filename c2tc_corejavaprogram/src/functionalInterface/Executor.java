package functionalInterface;

public class Executor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Message m1= (n)->{ System.out.println("Enter Greeting: "+n);};
	    m1.greeting("welcome");

}
}