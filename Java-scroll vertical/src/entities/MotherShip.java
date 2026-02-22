package entities;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import utils.MiBufferedImage;


public class MotherShip {
    private MiBufferedImage miBufferedImage;
    private BufferedImage bufferedImage;
	private int x,y;
	private int vx=8,vy;
	private int width, height;

    public MotherShip(int x, int y){
        miBufferedImage=new MiBufferedImage("/textures/mothership.png");
        bufferedImage=miBufferedImage.getBufferedImage();
        this.x=x;
        this.y=y;
    }
	public void paint(Graphics2D graphics2D) {
		graphics2D.drawImage(bufferedImage, x, y, null);
	}
}
