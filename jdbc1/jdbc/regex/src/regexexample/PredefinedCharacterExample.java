package regexexample;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PredefinedCharacterExample {

	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("a+");
		Matcher matcher = pattern.matcher("ababaaababbccbababcbebceee");
		
		while(matcher.find())
		{
			System.out.println(matcher.start()+"_____"+matcher.end()+" : "+matcher.group());
		}
	}

}
