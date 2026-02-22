/**
 * Clase NaveNodriza.
 */
package tasteam.componentes;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import tasteam.posicion.Posicion;
import tasteam.ventana.Imagen;

/**
 * Clase que representa la nave nodriza.
 * @author TAS-Team
 *
 */
public class NaveNodriza {
	/**
	 * Nombre de la imagen del componente.
	 */
	private static final String IMAGEN = "naveNodriza.png";
	/**
	 *  
	 */
	private Posicion posicion;
	/**
	 * 
	 */
	private BufferedImage imagen;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public NaveNodriza() {
		try {
			jbInit();
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}

	/**
	 * 
	 * @param posicion
	 */
	public NaveNodriza(Posicion posicion) {
		this.posicion = posicion;
		jbInit();
		// Se establece el cuerpo de la imagen.
		this.posicion.setCuerpo(imagen.getWidth(), imagen.getHeight());
	}

	/*
	 * Se crea una imagen y se obtiene en un buffer.
	 */
	private void jbInit() {
		Imagen i = new Imagen(IMAGEN);
		setImagen(i.getImagen());
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * @return the posicion
	 */
	public Posicion getPosicion() {
		return posicion;
	}

	/**
	 * @param posicion the posicion to set
	 */
	public void setPosicion(Posicion posicion) {
		this.posicion = posicion;
	}

	/**
	 * @return the imagen
	 */
	public BufferedImage getImagen() {
		return imagen;
	}

	/**
	 * @param imagen the imagen to set
	 */
	public void setImagen(BufferedImage imagen) {
		this.imagen = imagen;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Metodo que añade al contexto de buffer lo que se quiere dibujar.
	 * @param contexto
	 */
	public void dibujar(Graphics2D  contexto){
		contexto.drawImage(imagen, posicion.getCoordenadaX(), posicion.getCoordenadaY(), imagen.getWidth(), imagen.getHeight(), null);
	}

}
