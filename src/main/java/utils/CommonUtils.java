package utils;

import java.util.Date;

public class CommonUtils {
	
	public static final int implicit_wait_time = 10;
	public static final int page_wait_time = 15;
	public static final int explicit_wait_time = 30;
	
	public String getEmailWithTimeStamp() {
		Date date = new Date();
		return "abcdef"+date.toString().replace(" ","_").replace(":","_")+"@gmail.com";
	}
}
