package entities;

import utils.MiBufferedImage;

public class Enemy extends Sprite{
    public Enemy(int x, int y, int vy){
        super(x,y,vy);
        //Tenemos que meterle la foto para obtenerle el bufferedImage
        MiBufferedImage miBufferedImage=new MiBufferedImage("/textures/enemy.png");
		setImage(miBufferedImage.getBufferedImage());
		//System.out.println("El hilo de un enemy ha comenzado");
    }
    @Override
    public void run() {
    	while(true){
    		try {
    			//Tiempo de espare
				sleep(300);
			} catch (InterruptedException e) {}
        	y=y+vy;
        	if (getY()>500) setY(0);
        	
        	//System.out.println("y:"+String.valueOf(getY()));
    	}

    }

    
}
