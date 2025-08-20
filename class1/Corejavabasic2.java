package class1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Corejavabasic2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr2 = {1,2,3,4,5,6,7,8,9,10,122};
		
		//2,4,6,8,10
		
		for (int i=0;i<arr2.length;i++)
		{
			if (arr2[i] %2 ==0)
			{
				System.out.println(arr2[i]);
				
			}
			
			else {
				
				System.out.println(arr2[i] + "is not multiple of 2");
		
			}
		}
		ArrayList<String> a = new ArrayList<String>();
		a.add("Soubhagya");
		a.add("Patra");
		a.add("Babuni");
		a.add("Subhashree");
		System.out.println(a.get(3));
		
		for (int i=0;i<a.size();i++)
		{
			
			System.out.println(a.get(i));
		}
		
		for( String val :a) 
		{
			
			System.out.println(val);
			
		}
			//item is present in Arraylist
		System.out.println(a.contains("Subhashree"));
		String[] name = {"Soubhagya", "Patra", "Chagal"};
		List<String> nameArrayList = Arrays.asList(name);
		nameArrayList.contains("Subhashree");
		
		}
		
		

	}


