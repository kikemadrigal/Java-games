/**
 * Clase Bomba.
 */
package tasteam.componentes;

import tasteam.posicion.*;
import tasteam.ventana.Imagen;
import tasteam.ventana.PropiedadVentana;

/**
 * Clase que representa la bomba.
 * @author TAS-Team
 *
 */
public class Bomba extends Generico implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Nombre de la imagen del componente.
	 */
	private static final String IMAGEN = "bomba.png";
	/**
	 * Objetivo a destruir.
	 */
	private Marciano mutante; 

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public Bomba() {
		try {
			jbInit();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param velocidad
	 * @param posicion
	 * @param mutante
	 */
	public Bomba(int velocidad, Posicion posicion, Marciano mutante) {
		super(velocidad);
		this.mutante = mutante;
		jbInit();
		setPosicion(posicion);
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
	 * Método run que ejecuta el hilo, hasta que termine la partida o que finalice ya 
	 * sea por que sale de la partida o por que ha colisionado con un marciano mutante.
	 */
	public void run() {
		while (isEnPantalla()) {
			try {
				Thread.currentThread();
				Thread.sleep(PropiedadVentana.VELOCIDAD_MOVIMIENTO);
			} catch (InterruptedException e){}

			setPosicion(Direccion.perseguir(getPosicion(), mutante.getPosicion(), getVelocidad()));
			//Si ha habido colisión con el marciano mutante.
			if (PropiedadVentana.isColision(mutante.getPosicion(), getPosicion())) {
				mutante.destruir();
				setEnPantalla(false);
			}
		}
	}

}
