/**
 * Clase Laser.
 */
package tasteam.componentes;

import java.util.List;
import tasteam.posicion.*;
import tasteam.ventana.Imagen;
import tasteam.ventana.PropiedadVentana;

/**
 * Clase que representa el laser que dispara de la nave.
 * @author TAS-Team
 *
 */
public class Laser extends Generico implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Nombre de la imagen del componente.
	 */
	private final static String IMAGEN = "laser.png";
	/**
	 * Lista de marcianos.
	 */
	private List<Marciano> marcianos;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public Laser() {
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
	 * @param marcianos
	 */
	public Laser(int velocidad, Posicion posicion, List<Marciano> marcianos) {
		super(velocidad);
		this.marcianos = marcianos;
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
	 * @return the marcianos
	 */
	public List<Marciano> getMarcianos() {
		return marcianos;
	}

	/**
	 * @param marcianos the marcianos to set
	 */
	public void setMarcianos(List<Marciano> marcianos) {
		this.marcianos = marcianos;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Método run que ejecuta el hilo, hasta que termine la partida o que finalice ya 
	 * sea por que sale de la partida o por que ha colisionado con un marciano.
	 */
	@Override
	public void run() {
		while (isEnPantalla()) {
			try {
				sleep(PropiedadVentana.VELOCIDAD_MOVIMIENTO);
			} catch (InterruptedException e) {}

			setPosicion(Direccion.mover(getPosicion(), getVelocidad(), Direccion.ARRIBA));

			//Si se sale del escenario.
			if (!PropiedadVentana.isDentroVentana(getPosicion(), Direccion.ARRIBA)) {
				setEnPantalla(false);
			}

			//Si alcanza a algun marciano. Se recorren la lista y se comprueba si hay alguna colisión.
			for (Marciano marciano : marcianos) {
				//Si ha habido colisión con un marciano.
				if (PropiedadVentana.isColision(marciano.getPosicion(), getPosicion())) {
					//Si es no mutante
					if (marciano.getEstado() == EstadoMarciano.NORMAL) {
						marciano.destruir();						
					}
					//Ya que ha habido una colisión se elimina el laser.
					setEnPantalla(false);
				}
			}
		}
	}

}
