package pack1;

public class Test2 {
	public static void main(String[] args) {
		String s1 = new String("gudu");
		String s2 = new String("gudu");
		
		System.out.println(s1 == s2);//false
		System.out.println(s1.equals(s2));//true
		
		StringBuffer s3 = new StringBuffer("sarada");
		StringBuffer s4 = new StringBuffer("sarada");
		
		System.out.println(s3 == s4);//false
		System.out.println(s3.equals(s4));//true
		
		System.out.println("----------------------");
		String s5 = new String("sarada");
		
		s5.concat(" boy");
		System.out.println(s5);//sarada
		
		s5.concat(" good");
		System.out.println(s5);//sarada
		
		s5 = s5.concat(" very");//sarada very
		System.out.println(s5);
	}
}
