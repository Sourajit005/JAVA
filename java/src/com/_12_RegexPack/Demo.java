package com._12_RegexPack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Demo {
	public static void main(String[] args) {
/*
		String exp = "a.a";
		String s = "akatbbefacar";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		System.out.println(m.find());//True
		System.out.println(m.find());//True
		System.out.println(m.find());//True
		System.out.println(m.find());//False
		
		while(m.find())
			System.out.println(exp);
		
		while(m.find()) {
			System.out.println(m.group());
		}
*/
		//----------------------------------------------------------------------------------------

//		String exp "a.a";
//		String s = "akatbbefacar";
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		while(m.find()) {
//			System.out.println(m.group());
//		}
	/*  OUTPUT:
			aka
			aca
			
		Explanation: 
		Here, a.a means inside two 'a' char a special char is present so if we run it. it will give the outputs as the outputs present. 
*/
		//---------------------------------------------------------------------------------------
//		String exp = "[abc]b";
//		String s = "aabcbefadbar";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
	/*	output:
			ab
			cb
			
		explanation : the given expression matches with two character string.
		in the two character 1st char can be a or b or c but the 2nd char should be b.
	*/	
		//------------------------------------------------------------------------------------------
//		String exp = "[ab][ab]";
//		String s = "abababbaaaba";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
		/*output:
			ab
			ab
			ab
			ba
			aa
			ba
		explanation: Here, the given expression matches with two char.class first char can be a or b and second char can be a or b.*/
		//------------------------------------------------------------------------------------------
//		String exp = "[.]";
//		String s = "ab.a.ba.bb.a.aaba";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
//		output:
//			.
//			.
//			.
//			.
//			.
//		Explanation: The expression[.] matches with the dot character.
		//------------------------------------------------------------------------------------------
		
//		[a b] it is charset => a (or) b
//		[a-z] => match a to z any char
//		[A-Z] => natch A to Z any char
//		[a-zA-Z0-9] => match anything in between these
//		[0-9] => only number char
//		[^a-z] => except these we can write anything
//		[^a-zA-Z0-9] => match anything not in between these
		
		//------------------------------------------------------------------------------------------
		
//		String exp = "[0-9][a-z]";
//		String s = "ab2db3rb5bdbdb9";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
//		output:
//			2d
//			3r
//			5b
//		Explanation: Here the left any one char will be present before any one char of the next array.
		
		//------------------------------------------------------------------------------------------
		
//		String exp = "[0-9]";
//		String s = "ab2db3rb5bdbdb9";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
		//only numbers.
		
		//------------------------------------------------------------------------------------------
		
//		String exp = "[0-9]";
//		String s = "ab2db3rb5bdbdb9";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		int sum = 0;
//		while(m.find()) 
//			sum += Integer.parseInt(m.group());
//		System.out.println("The total Sum of numbers in the string is : " + sum);
		
		//------------------------------------------------------------------------------------------
		
//		String exp = "[0-9]";
//		String s = "ab2db3rb5bdbdb9";
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		int sum = 0;
//		while(m.find()) 
//			sum += Integer.parseInt(m.group());
//		System.out.println("The total Sum of numbers in the string is : " + sum);
		
		//------------------------------------------------------------------------------------------
		
//		String s = "Java is easy";
//		s = s.replace(" ", "");
//		System.out.println(s);
//		
//		String s1 = "Sōūr12@2j45i7t";
//		s1 = s1.replaceAll("[0-9]", "");
//		System.out.println(s1);
		
		//------------------------------------------------------------------------------------------
		//([a-z]) -> one char group
		
//		String exp = "([a-z][A-Z])";
//		String s = "aAbCdDeT";
//		
//		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
		
		//------------------------------------------------------------------------------------------
//		([a-z])([a-z])||2 -> after making a group of 1st char and 2nd char after that the same 2nd group char will be the 3rd char;
//		String exp = "([a-z])([a-z])\\2";
//		String s = "abcdeeff";
		
//		String exp = "([a-z])\\1";
//		String s = "abcdeeff";
		
//		String exp = "([a-z][a-z])\\1";
//		String s = "banana";
		//meaning: here the group must have the value as the prev grp
		
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
//		
		//------------------------------------------------------------------------------------------
		/*
		SPECIAL QUANTIFIERS:
			
		{n} => count number of previous Character.
		{m,n} => min, max  respectively, count number of previous Character.
		{m, } => min, max  respectively, here count the min no. of previous char for first one, and maximum available for the 2nd char
		*/
//		String exp = "ab{2}";
//		String s = "ababbbabbbbb";
//			abb
//			abb
//		String exp = "ab{1,5}";
//		String s = "ababbbabbbbbabbbbbbbbbbbbbbb";
//			ab
//			abbb
//			abbbbb
//			abbbbb
//		String exp = "ab{1,}";
//		String s = "ababbbabbbbbabbbbbbbbbbbbbbb";
//			ab
//			abbb
//			abbbbb
//			abbbbbbbbbbbbbbb

		//-----------------------------------------------------------------------------------
//		String exp ="[6789][0-9]{9}";
//		String s = "Andy's favourite toy ";
//		Pattern p = Pattern.compile(exp);
//		Matcher m = p.matcher(s);
//		
//		while(m.find()) {
//			System.out.println(m.group());
//		}
		
		//------------------------------------------------------------------------------------
		/*
//		WAJP to validate a mobile number. 
		String exp = "[6789][0-9]{9}";
		String s = "R8695894855";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		if(m.matches()) 
			System.out.println("Valid Movile Number");//matches() method Attempts to match the entire region against the pattern.If the match succeeds then more information can be obtained via the start, end, and group methods.
//Returns:
//true if, and only if, the entire region sequence matches this matcher's pattern
		else 
			System.out.println("Invalid mobile number");
		*/
		
		//--------------------------------------------------------------------------------------
		/*
		Quantifiers:
			* => (0 or more)
			+ => (1 or more)
			? => (zero or only one)
		*/
		/*
		String exp ="ab*";
		String s = "aababbabbbaaabb";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) {
			System.out.println(m.group());
		}
		
		output:
			a
			ab
			abb
			abbb
			a
			a
			abb
		*/
		/*
		String exp ="ab+";
		String s = "aababbabbbaaabb";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) {
			System.out.println(m.group());
		}
		output:
			ab
			abb
			abbb
			abb
		*/
		/*
		String exp ="ab?";
		String s = "aababbabbbaaabb";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		while(m.find()) {
			System.out.println(m.group());
		}
		output:
			a
			ab
			ab
			ab
			a
			a
			ab
		*/
		//------------------------------------------------------------------------------------------
		//WAJP to validate GMAIL. 
		
		/*
		String exp="[a-z][a-z0-9]+@gmail[.]com";
		String s = "abc@gmail.com";
		
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		if(m.matches()) {
			System.out.println("Valid MailID");
		}else {
			System.out.println("Invalid MailID");
		}
		*/	
		
		//----------------------------------------------------------------------------------------------
		//WAJP to validate password.
		/*
		- min. 4 to max.10
		- min. one Special Char, 
		- min. one LowerCase Char, 
		- min. one UpperCase Char
		*/
		
		String exp = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[a-zA-Z0-9]).{4,10}";
		String s = "Sour@#009";
		Pattern p = Pattern.compile(exp);
		Matcher m = p.matcher(s);
		
		if(m.matches()) {
			System.out.println("Valid Password");
		}else {
			System.out.println("Invalid Password");
		}
	}

}
