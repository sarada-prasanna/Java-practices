package ObserverDP;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Subject
{
	List<Observer> subscribers = new ArrayList<Observer>();

	@Override
	public void subscribe(Observer ob) {
		this.subscribers.add(ob);
		
	}

	@Override
	public void unScribe(Observer ob) {
		this.subscribers.remove(ob);
	}

	@Override
	public void neewVideoUploaded() {
		for(Observer ob : this.subscribers)
		{
			ob.notified();
		}		
	}
}
