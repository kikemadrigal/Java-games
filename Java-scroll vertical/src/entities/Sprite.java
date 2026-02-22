package entities;

import java.awt.Graphics2D;
import utils.MiBufferedImage;
import java.awt.image.BufferedImage;

public class Sprite extends Thread {
	protected BufferedImage bufferedImage;
	protected int x,y;
    //Velocidad horizontal, velocidad vertical
	protected int vx=8,vy;
	protected int width, height;
    /**
	 * Para saber cuando est� el elemento en la pantalla (para dibujarlo).
	*/
	protected boolean enPantalla = false;
    protected Sprite(){}
    protected Sprite(int x, int y,int vy){
        this.x=x;
        this.y=y;
        this.vy=vy;
    }

	public BufferedImage getImagen() {
		return bufferedImage;
	}


	public void setImage(BufferedImage bufferedImage) {
		this.bufferedImage = bufferedImage;
	}
    public void setX(int x) {
    	this.x=x;
    }
    public void setY(int y) {
    	this.y=y;
    }
	public int getX() {
    	return this.x;
    }
    public int getY() {
    	return this.y;
    }
    public int getVY() {
    	return this.vy;
    }
	public void setPosition(int x, int y){
        this.x=x;
        this.y=y;
        enPantalla=true;
    }
    
    public boolean isEnPantalla() {
		return enPantalla;
	}
    public void paint(Graphics2D graphics2D) {
		graphics2D.drawImage(bufferedImage, x, y, null);
	}
}
