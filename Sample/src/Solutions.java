import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;



class Result {

    /*
     * Complete the 'processLogs' function below.
     *
     * The function is expected to return a STRING_ARRAY.
     * The function accepts following parameters:
     *  1. STRING_ARRAY logs
     *  2. INTEGER maxSpan
     */

    public static List<String> processLogs(List<String> logs, int maxSpan) {
    // Write your code here
    	
    List<LogData> ldList = new ArrayList<LogData>();
    	 logs.stream().forEach((log)->{    		 
    		 String logStr[]=log.split(" ");   
    		// System.out.println(logStr.length);
    		 if(logStr.length >=3) {
    		 if(logStr[2].equalsIgnoreCase("sign-in")) {
    			 List<LogData> getLd =  ldList.stream().filter((lo)->{return lo.getId() == Integer.parseInt(logStr[0]); }).collect(toList());
    			 LogData ld = null;
    			 if(getLd.size() > 0) {
    				 ld =getLd.get(0);
    				 ld.setId(Integer.parseInt(logStr[0]));
    				 ld.setSignIn(Integer.parseInt(logStr[1]));
    				 ld.setTimeDelta(ld.getSignOut()-ld.getSignIn());
    				 System.out.println(ld.getSignOut()+"="+ld.getSignIn());
    			 }else {
    				 ld = new LogData();
    				 ld.setId(Integer.parseInt(logStr[0]));
    	    			ld.setSignIn(Integer.parseInt(logStr[1]));
    	    			ldList.add(ld);
    			 }
    			
    			
    		 }else if(logStr[2].equalsIgnoreCase("sign-out") ){
    			 List<LogData> getLd =  ldList.stream().filter((lo)->{return lo.getId() == Integer.parseInt(logStr[0]); }).collect(toList());
    			 LogData prevld = null;
    			 if(getLd.size() > 0) {
    				 prevld =getLd.get(0);
    				 prevld.setSignOut(Integer.parseInt(logStr[1]));
    				 prevld.setTimeDelta(prevld.getSignOut()-prevld.getSignIn());
    			 }else {
    				 prevld = new LogData();
    				 prevld.setId(Integer.parseInt(logStr[0]));
    				 prevld.setSignOut(Integer.parseInt(logStr[1]));
    				 ldList.add(prevld);
    			 }
    			   
    			
    			 			
    		 } 
    		 }
         });
    	 List<Integer> output = ldList.stream().filter(ld->{return ld.getTimeDelta()!=-1 && ld.getTimeDelta() <= maxSpan;}).map(ld->{return ld.getId();}).sorted().collect(toList());
    	 
    	 return output.stream().map(String::valueOf).collect(toList());
    }
   
}

class LogData{
	int Id;
	int signIn;
	int signOut;
	int timeDelta = -1;
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public int getSignIn() {
		return signIn;
	}
	public void setSignIn(int signIn) {
		this.signIn = signIn;
	}
	public int getSignOut() {
		return signOut;
	}
	public void setSignOut(int signOut) {
		this.signOut = signOut;
	}
	public int getTimeDelta() {
		return timeDelta;
	}
	public void setTimeDelta(int timeDelta) {
		this.timeDelta = timeDelta;
	}
	
	
}

public class Solutions {
    public static void main(String[] args) throws IOException {
    	List<String> logs = new ArrayList();
    	logs.add("2");
    	logs.add("1 2 sign-out");
    	logs.add("1 1 sign-in");
    	logs.add("1");
    	//logs.add("12 100 sign-in");
    	//logs.add("12 120 sign-out");
    	System.out.println("test");
    	Result.processLogs(logs, 1).forEach(System.out::println);
    }
}
