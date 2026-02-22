package utils;


import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

public class MiBufferedImage {
	BufferedImage bufferedImage=null; //imagen le�da del disco 

	public MiBufferedImage(String rutaImagen) {
		System.out.print(rutaImagen);
		 //leer imagen del disco como BufferedImage 
		try { 
			 //Obtener la direcci�n URL donde est� la imagen 
			URL url = getClass().getResource(rutaImagen); 
			if (url==null) 
				System.out.println("no hay url"); 
			bufferedImage= ImageIO.read(url); 
		}catch (IOException e) { 
				System.out.println("fallo al cargar"); 
		} 
	}
	public BufferedImage getBufferedImage() {
		return bufferedImage;
	}

	public int getWidth(){
		return bufferedImage.getRaster().getWidth();
	}
	public int getHeight(){
		return bufferedImage.getRaster().getHeight();
	}

}
