package Assignment_Day_11;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Sort_map_with_Key {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,Integer> m=new HashMap<>();
		m.put("Rahul",101);
		m.put("Sara",205);
		m.put("Dhairya",111);
		m.put("Vivan",315);
		m.put("Farhan",109);
		
		Map<String,Integer> map=new TreeMap<>(m);
		
		System.out.println("Sorted Map: "+map);

	}

}
