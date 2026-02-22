/**
 * Clase Ventana.
 */
package tasteam.ventana;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Clase para mostrar la imagen de fondo en la ventana.
 * @author TAS-Team
 *
 */
public class Ventana {
	//Buffer para cargar la imagen de la ventana.
	private BufferedImage imagen;

	/**
	 * Constructor de la imagen de fondo.
	 */
	public Ventana() {
		//Se crea una imagen y se obtiene en un buffer.
		Imagen i = new Imagen("imagen.jpg");
		this.imagen = i.getImagen();
	}

	/**
	 * Método que añade al contexto de buffer lo que se quiere dibujar.
	 * @param contexto
	 */
	public void dibujar(Graphics2D  contexto) {
		contexto.drawImage(imagen, 0, 0, PropiedadVentana.ANCHO, PropiedadVentana.ALTO, null);		
	}

	public BufferedImage getImagen() {
		return imagen;
	}

}
