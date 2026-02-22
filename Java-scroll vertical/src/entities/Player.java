package entities;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import utils.MiBufferedImage;


public class Player {
	private MiBufferedImage miBufferedImage;
	private BufferedImage bufferedImage;
	private int x,y;
	private int vx=8,vy;
	private int width, height;
	private int lives;
	private int score;
	public Player(int x,int y, int lives) {
		miBufferedImage=new MiBufferedImage("/textures/player.png");
		bufferedImage=miBufferedImage.getBufferedImage();
		this.x=x;
		this.y=y;
		this.width=miBufferedImage.getWidth();
		this.height=miBufferedImage.getHeight();
		this.lives=lives;
		this.score=0;
	}
	public void paint(Graphics2D graphics2D) {
		//contexto.drawImage(imagen, posicion.getVerticeArrI().getPosicionX(), posicion.getVerticeArrI().getPosicionY(), 60, 75, null);
		graphics2D.drawImage(bufferedImage, x, y,60,75, null);
	}
	
	public void right(){
		if (x<800)
			this.x=x+vx;
	}
	
	public void left(){
		if (x>0)
			this.x=x-vx;
	}

	public void setLives(int lives){
		this.lives=lives;
	}
	public int getLives(){
		return lives;
	}
	public void setScore(int score){
		this.score=score;
	}
	public int getScore(){
		return score;
	}
}
