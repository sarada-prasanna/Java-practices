package PrototypeDP;

import java.util.ArrayList;
import java.util.List;

public class NetworkConnection implements Cloneable
{
	private String IP;
	private String importantData;
	private List<String> domains = new ArrayList<String>();
	public String getIP() {
		return IP;
	}
	public void setIP(String iP) {
		IP = iP;
	}
	public String getImportantData() {
		return importantData;
	}
	public void setImportantData(String importantData) {
		this.importantData = importantData;
	}
	public List<String> getDomains() {
		return domains;
	}
	public void setDomains(List<String> domains) {
		this.domains = domains;
	}
	public void loadImportantData()
	{
		this.importantData = "very very important data";
		
		domains.add("www.google.com");
		domains.add("www.youtube.com");
		domains.add("www.linkedin.com");
		domains.add("www.github.com");
	}
	
	@Override
	public String toString() {
		return "NetworkConnection [IP=" + IP + ", importantData=" + importantData + ", domains=" + domains + "]";
	}
	@Override
	protected Object clone() throws CloneNotSupportedException 
	{
		//logic for cloning
		NetworkConnection connection = new NetworkConnection();
		connection.setIP(this.getIP());
		connection.setImportantData(this.getImportantData());
		
		for(String d : this.getDomains())
		{
			connection.getDomains().add(d);
		}
		
		
		return connection;
	}

}
