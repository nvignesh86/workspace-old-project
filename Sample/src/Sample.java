import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Sample {
	
	public static void main(String args[]) {
		int N = -999;
		boolean negative = 0 > N;
		
		String s = String.valueOf(Math.abs(N));
		
		List<Integer> newList = Arrays.asList(s.split("")).stream().map(Integer::parseInt).collect(Collectors.toList());
		List<Integer> finalList = new ArrayList<Integer>();
		
		boolean inserted = false;
		for(int i=0;i<newList.size();i++) {
		
			if(!inserted && !negative && newList.get(i) < 5) {
				finalList.add(5);
				finalList.add(newList.get(i));
				inserted = true;
			}else if(!inserted && negative && newList.get(i) > 5) {
				finalList.add(5);
				finalList.add(newList.get(i));
				inserted = true;
			}
			else {
				finalList.add(newList.get(i));
			}
		}
		
		System.out.println(finalList);
		Integer ss = Integer.parseInt(finalList.stream().map(String::valueOf).collect(Collectors.joining()));
		if(negative) {
			ss = (~(ss-1));
		}
		System.out.println(ss);
	}
}
