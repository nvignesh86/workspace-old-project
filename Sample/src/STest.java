import java.util.Arrays;

public class STest {
	static int cntgloves(int arr[], int n) 
	{ 
	    int count = 0; 
	    Arrays.sort(arr); 
	    for (int i = 0; i < n - 1;)
	    { 
	        if (arr[i] == arr[i + 1])  
	        { 
	            count++; 
	            i = i + 2; 
	        } 
	        else
	        { 
	            i++; 
	        } 
	    } 
	    return count; 
	} 

	public static void main(String[] args) 
	{ 

	    int arr[] = { 3, 5, 6, 3, 3, 5}; 

	    int n = arr.length; 

	  

	    System.out.println(cntgloves(arr, n)); 
	} 
}
