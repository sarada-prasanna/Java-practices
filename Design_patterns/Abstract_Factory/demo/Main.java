package demo;

import demo.uifactory.MacUIFactory;
import demo.uifactory.WinUIFactory;

public class Main {
	public static void main(String[] args) {
		Application application1 = new Application(new MacUIFactory());
		application1.paint();
		
		Application application2 = new Application(new WinUIFactory());
		application2.paint();
	}
}
