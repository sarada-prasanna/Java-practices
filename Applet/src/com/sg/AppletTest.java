package com.sg;

import java.applet.Applet;
import java.awt.Graphics;

public class AppletTest extends Applet{
	
	@Override
	public void paint(Graphics g) {
		g.drawString("Hello world ", 25, 50);
	}

}
