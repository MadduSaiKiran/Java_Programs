package javaPracticePrograms;

import java.util.Arrays;
import java.util.HashMap;

public class checkAnagrams {
	public static boolean isAnagramsUsingArraysApproach(String s1, String s2) {
		//This method is only limitations to the Lowercase chars
		int[] a=new int[26],b=new int[26];
		if(s1.length()==s2.length()) {
			for(int i=0;i<s1.length();i++) {
				char c1=s1.charAt(i);
				char c2=s2.charAt(i);
				a[c1-'a']++;
				b[c2-'a']++;
			}
		}
		else {
			return false;
		}
		
		return Arrays.equals(a, b);
	}
	public static boolean isAnagramsUsingStringMethods(String s1 , String s2) {
	
		for(char c:s1.toCharArray()) {
			int index=s2.indexOf(c);
			if(index!=-1) {
				s2=s2.substring(0,index)+s2.substring(index+1);
			}
			else {
				return false;
			}
		}
		if(s2.length()==0) {
			return true;
		}
		return false;
	}
	public static boolean isAnagramsUsingMapsMethods(String s1 , String s2) {
		if(s1.length()!=s2.length())
		{
			return false;
		}
		else {
			HashMap<Character,Integer> hm1=countChars(s1);
			HashMap<Character,Integer> hm2=countChars(s2);;
			System.out.println(hm1);
			System.out.println(hm2);
			if(hm1.equals(hm2)) 
				return true;
			else 
				return false;		
		}
		
	}
	public static HashMap<Character,Integer> countChars(String s){
		HashMap<Character,Integer> hm=new HashMap<Character,Integer>();
		if(s.length()==0) {
			System.out.println("Given Length is Zero");
		}
		else {
			for(char c:s.toCharArray()) {
				if(hm.containsKey(c)) {
					hm.put(c, hm.get(c)+1);
				}
				else {
					hm.put(c,1);
				}
			}
		}
		return hm;
		
	}
	public static void main(String[] args) {
		System.out.println(isAnagramsUsingMapsMethods("etjb", "ajet"));
		System.out.println(isAnagramsUsingMapsMethods("eAAta", "aAAet"));
		
		
	}

}
