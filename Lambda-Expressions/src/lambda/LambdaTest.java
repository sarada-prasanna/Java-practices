package lambda;

interface Message{
	void message();
}
interface Chat extends Message{
	void chat();
}
class ChatMessage implements Message,Chat{
	@Override
	public void message() {
		System.out.println("Hello java is awesome");
	}

	@Override
	public void chat() {
		System.out.println("Spring boot");
	}
}
public class LambdaTest {
	public static void main(String[] args) {
		ChatMessage chatMessage = new ChatMessage();
		chatMessage.message();
		chatMessage.chat();
		
		Message message = new ChatMessage();
		message.message();
		
		Message message2 = () -> {
			System.out.println("lambda");
		};
		message2.message();
	}
}
