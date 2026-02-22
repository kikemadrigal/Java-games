/**
 * Clase Disparo.
 */
package tasteam.componentes;

import tasteam.listener.NaveEvent;
import tasteam.listener.NaveListener;
import tasteam.posicion.*;
import tasteam.ventana.Imagen;
import tasteam.ventana.PropiedadVentana;

/**
 * Clase que representa el disparo de los marcianos.
 * @author TAS-Team
 */
public class Disparo extends Generico implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Nombre de la imagen del componente.
	 */
	private static final String IMAGEN = "disparo.png";
	/**
	 * Objetivo a destruir.
	 */
	private Nave nave;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public Disparo() {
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
	 * @param nave
	 */
	public Disparo(int velocidad, Posicion posicion, Nave nave) {	
		super(velocidad);
		this.nave = nave;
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
	 * @return the nave
	 */
	public Nave getNave() {
		return nave;
	}
	/**
	 * @param nave the nave to set
	 */
	public void setNave(Nave nave) {
		this.nave = nave;
	}

	/*
	 ********************************************************************************************** 
	 */

	// Emisor. La fuente de sucesos (source)
	//private Vector naveListeners = new Vector();
	private NaveListener naveListener; // un único oyente (la partida)

	public synchronized void addNaveListener(NaveListener listener) { // addActionListener
		//naveListeners.addElement(listener);
		naveListener = listener;
	}
	public synchronized void removeNaveListener(NaveListener listener) { // removeActionListener
		//naveListeners.removeElement(listener);
		naveListener = null;
	}
	private void notificarCambio(NaveEvent event) { // fireActionPerformed
		/*Vector lista;
		synchronized (this) {
			lista = (Vector) naveListeners.clone();
		}
		for (int i = 0; i < lista.size(); i++) {
			NaveListener listener = (NaveListener) lista.elementAt(i);
			listener.enteradoNaveAlcanzada(event);
		}*/
		naveListener.enteradoNaveAlcanzada(event);
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Método run que ejecuta el hilo, hasta que termine la partida o que finalice ya 
	 * sea por que sale de la partida o por que ha colisionado con la nave.
	 */
	public void run() {
		while (isEnPantalla()) {
			try {
				Thread.currentThread();
				Thread.sleep(PropiedadVentana.VELOCIDAD_MOVIMIENTO);
			} catch (InterruptedException e){}

			getPosicion().setPosicion(Direccion.mover(getPosicion(), getVelocidad(), Direccion.ABAJO));

			//Si se sale del escenario.
			if (!PropiedadVentana.isDentroVentana(getPosicion(), Direccion.ABAJO))
				setEnPantalla(false);

			//Si hay colisión con la nave.
			if (PropiedadVentana.isColision(nave.getPosicion(), getPosicion())) {
				setEnPantalla(false);
				NaveEvent event = new NaveEvent(this);
				notificarCambio(event);
			}
		}
	}

}
