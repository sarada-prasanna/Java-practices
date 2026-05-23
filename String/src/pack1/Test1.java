package pack1;

public class Test1 {
	public static void main(String[] args) {
		String s1 = "sarada";
		String s2 = "gudu";
		System.out.println(s1 + s2);
		
		String s3 = new String("java");
		System.out.println(s3);
		
		s3 = "python";
		System.out.println(s3);
		
		//string is immutable 
		String s4 = new String("aaa");
		s4.concat("bbb");
		System.out.println(s4);
		
		//string buffer is mutable
		StringBuffer s5 = new StringBuffer("aaa");
		s5.append("bbb");
		System.out.println(s5);
	}
}
