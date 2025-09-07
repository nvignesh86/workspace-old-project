
public class CircularPrinter {
	
	public static void main(String args[]) {
		String input= "BZA";
		String str = "A"+input; // Append A for initial pointer
		int count = 0;
		for(int i=0;i<str.length()-1;i++) {
			int diff = Math.abs(str.charAt(i) - str.charAt(i+1));
			if(diff>13) {
				count = count +(26-diff);
			}else {
				count = count +(diff);
			}
		}
		System.out.println("Count->"+count);
	}

}
