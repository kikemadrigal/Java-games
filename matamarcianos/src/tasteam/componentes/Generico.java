/**
 * Clase abstracta Generico.
 */
package tasteam.componentes;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import tasteam.posicion.Posicion;

/**
 * Clase que factoriza atributos y comportamiento común a varios componentes.
 * @author TAS-Team
 *
 */
public abstract class Generico extends Thread {
	/**
	 * Indica el número de saltos en puntos en que se va a mover.
	 */
	private int velocidad;
	/**
	 * Posición del elemento.
	 */
	private Posicion posicion;
	/**
	 * Para saber cuando está el elemento en la pantalla (para dibujarlo).
	 */
	private boolean enPantalla = false;
	/**
	 * Buffer donde almacenar la imagen.
	 */
	private BufferedImage imagen;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	protected Generico() {}

	/**
	 * @param velocidad
	 */
	protected Generico(int velocidad) {
		this.velocidad = velocidad;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * @return the velocidad
	 */
	public int getVelocidad() {
		return velocidad;
	}

	/**
	 * @param velocidad the velocidad to set
	 */
	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}

	/**
	 * @return the posicion
	 */
	public Posicion getPosicion() {
		return posicion;
	}

	/**
	 * Cuando se establece la posición se establece el cuerpo del elemento.
	 * @param posicion
	 */
	public void setPosicion(Posicion posicion) {
		if (imagen == null) {
			throw new IllegalStateException("Error: setCuerpo imagen null");
		}
		this.posicion = posicion;
		this.posicion.setCuerpo(imagen.getWidth(), imagen.getHeight());
		setEnPantalla(true);
	}

	/**
	 * 
	 * @return
	 */
	public boolean isEnPantalla() {
		return enPantalla;
	}

	/**
	 * @param disparando the disparando to set
	 */
	public void setEnPantalla(boolean enPantalla) {
		this.enPantalla = enPantalla;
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

	/**
	 * Metodo que añade al contexto de buffer lo que se quiere dibujar.
	 * @param contexto
	 */
	public void dibujar(Graphics2D contexto) {
		contexto.drawImage(getImagen(), getPosicion().getVerticeSI().getCoordenadaX(), getPosicion().getVerticeSI().getCoordenadaY(), getImagen().getWidth(), getImagen().getHeight(), null);
	}

}
