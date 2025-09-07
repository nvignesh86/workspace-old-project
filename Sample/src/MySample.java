import java.util.Arrays;

public class MySample {
	public static void main(String args[]) {
		String s = "-cat-ele?rat-mouse-?bird-";
		Arrays.asList(s.split("(-?)")).stream().forEach(System.out::println);
	}
}
