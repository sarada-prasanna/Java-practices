package ObserverDP;

public class Main {
	public static void main(String[] args) {
		YouTubeChannel channel = new YouTubeChannel();
		Subscriber gudu = new Subscriber("gudu");
		Subscriber sarada = new Subscriber("sarada");
		
		channel.subscribe(sarada);
		channel.subscribe(gudu);
		
		
		channel.neewVideoUploaded();
	}
}
