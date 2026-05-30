package Assignment_Day_11;



public class Max_frequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="massachusetts";
		int[] c=new int[256];
		
		
		for(char ch:s.toCharArray()) {
				c[ch]++;
			
		}
		
		int l=0;
		char m=' ';
		for(char ch:s.toCharArray()) {
			if(c[ch]>l) {
				l=c[ch];
				m=ch;
			}
		}
		System.out.println("Maximum repeating character in this string: "+m);
		System.out.println("Its frequency: "+l);

	}

}
