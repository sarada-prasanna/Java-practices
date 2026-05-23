package ObserverDP;

public interface Subject 
{
	public void subscribe(Observer ob);
	public void unScribe(Observer ob);
	public void neewVideoUploaded();
}
