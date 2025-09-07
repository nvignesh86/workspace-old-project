import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SSTest {
	public static void main(String[] args) {
	       int largestNumber = findLargest( 0);
	       System.out.println(largestNumber);
	   }
	   public static int findLargest( int N){
		   String val = String.valueOf(Math.abs(N));
	       StringBuilder sb = new StringBuilder(val);
	       int length = sb.length();
	       List<Integer> allCombinations = new ArrayList<>();
	       for(int i = length; i >= 0; i--){
	           sb.insert(i, 5);         
	           allCombinations.add(Integer.parseInt(sb.toString()));        
	           sb = new StringBuilder(val);      
	       }
	       System.out.println(allCombinations);      
	       if(N>=0) {
	    	   Collections.sort(allCombinations, Comparator.reverseOrder());
	       }else {
	    	   Collections.sort(allCombinations);
	       }
	       return N>=0?allCombinations.get(0):(~(allCombinations.get(0)-1));            
	   }
}
