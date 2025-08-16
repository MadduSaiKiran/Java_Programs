package javaPracticePrograms;

import java.util.HashMap;

public class countDuplicatesInString {
	public static HashMap<Character,Integer> countDuplicates(String s) {
	    char[]charString =s.toCharArray();
	    HashMap<Character,Integer> hm=new HashMap<Character,Integer>();
		for(char c:charString) {
			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c,1);
			}
		}
		return hm;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Character,Integer> countChars;
		countChars=countDuplicates("abbbccdddeffsaikiran");
		System.out.println(countChars.keySet());
		System.out.println(countChars.values());
		System.out.println(countChars);
		System.out.println("Below are the Count of Chars in the String: ");
		for(char i:countChars.keySet()){
			System.out.println(i+"->"+countChars.get(i));	
		}
	}

}
