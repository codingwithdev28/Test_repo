package Assignment_Day_11;

import java.util.HashMap;

public class Non_repeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Character,Integer> m=new HashMap<>();
		String str="Mathematics";
		String s=str.toLowerCase();
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			m.put(ch,m.getOrDefault(ch,0)+1);	
			
		}
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(m.get(ch)==1) {
				System.out.println("First non repeating character in string: "+ch);
				return;
			}
		}

	}

	

}
