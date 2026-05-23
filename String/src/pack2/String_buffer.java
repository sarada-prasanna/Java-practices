package pack2;

public class String_buffer {
	public static void main(String[] args) {
		String string = new String("sarada");
		System.out.println(string.length());
		
		StringBuffer buffer = new StringBuffer("sarada");
		System.out.println(buffer.length());
		System.out.println(buffer.capacity());
	}

}
