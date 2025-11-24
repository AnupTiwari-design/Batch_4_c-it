package Exception;

public class Demo {
	public static void main(String[] args) {

		        try {
		        	
		            int a = 10;
		            int b = 0;
		            int c = a / b; 
		            System.out.println(c);
		        }
		        catch (Exception e) {
		            System.out.println(e.getMessage());
		        }
		        try {
		        	int arr[]={1,2,3,4};
		        System.out.println(arr[9]);
		        }
		        
		        catch(Exception e){
		        	System.out.println(e.getMessage());
		        	
		        }
		        finally {
		        	System.out.println("always execute");
		        }
		       
	}}
