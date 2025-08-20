package class1;

public class Corejavabasic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//string is an object   //String Literal
		String s = "Soubhagya Patra learning";
		String s1 = "I am a tester";
		String s5 = "Good Human being";
		
		//new
		String s2 = new String ("Welcome");
		String s3 = new String ("Welcome");
		
		String S = "Soubhagya Patra learning";
		String[] splittedstring = s.split("Patra");
		System.out.println(splittedstring[0]);
		System.out.println(splittedstring[1]);
		System.out.println(splittedstring[1].trim());
		for (int i = s.length() - 1; i >= 0; i--) {
		    System.out.println(s.charAt(i));
		}
		
		

	}

}
