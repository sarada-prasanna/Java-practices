package pack2;

public class StringMethods 
{
	public static void main(String[] args) 
	{
		String s = "sarada";
		System.out.println(s.charAt(2));//r
		System.out.println(s.charAt(1));//a
		
		s = s.concat(" gudu");
		System.out.println(s);//sarada gudu
		
		String s1 = "GUDU";
		String s2 = "gudu";
		System.out.println(s1.equals(s2));//false 
		System.out.println(s1.equalsIgnoreCase(s2));//true
		System.out.println(s1.contentEquals(s2));//false
		System.out.println(s1.length() +" : "+s2.length());
		System.out.println(s1.isBlank());//false
		System.out.println(s1.isEmpty());//false
		
		String a = "abababab";
		System.out.println(a.replace("a", "v"));
		System.out.println(a.substring(3));
		System.out.println(a.substring(1, 2));
		System.out.println(a.indexOf(3));
		System.out.println(a.lastIndexOf("a"));
		System.out.println(a.toLowerCase());
		System.out.println(a.toUpperCase());
	}
}
