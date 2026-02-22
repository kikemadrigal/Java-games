package entities;

import java.awt.Graphics2D;

import utils.MiBufferedImage;

public class Background {
	MiBufferedImage miBufferedImage;
	public Background() {
		miBufferedImage=new MiBufferedImage("/textures/fondo.png");
	}
	public void paint(Graphics2D graphics2D) {
		graphics2D.drawImage(miBufferedImage.getBufferedImage(), 0, 0, null);
	}
}
