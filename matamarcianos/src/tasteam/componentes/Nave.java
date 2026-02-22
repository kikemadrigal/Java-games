/**
 * Clase Nave.
 */
package tasteam.componentes;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.EventObject;
import java.util.List;

import tasteam.listener.*;
import tasteam.posicion.*;
import tasteam.ventana.Imagen;
import tasteam.ventana.PropiedadVentana;

/**
 * Clase que representa la Nave de la partida.
 * @author TAS-Team
 *
 */
public class Nave implements MutanteListener, java.io.Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Nombre de la imagen del componente.
	 */
	private static final String IMAGEN = "nave.png";
	/**
	 * Incremento a sumar a la posición para mover la nave.
	 */
	private final static int COEFICIENTE_MOVIMIENTO = 30;
	/**
	 * Posicion de la nave.
	 */
	private Posicion posicion;
	/**
	 * Buffer para cargar la imagen.
	 */
	private BufferedImage imagen;
	/**
	 * Nave destruida (sin vidas).
	 */
	private boolean destruida = false;
	/**
	 * Laser que dispara la nave.
	 */
	private Laser laser;
	/**
	 * Velocidad del laser.
	 */
	private int velocidadLaser;
	/**
	 * Bomba que se lanza automáticamente cuando un marciano muta.
	 */
	private Bomba bomba;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public Nave() {
		try {
			jbInit();
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}

	/**
	 * Se crea una nave con la posición y añade a la posición el cuerpo del elemento.
	 * @param posicion
	 */
	public Nave(Posicion posicion, int velocidadLaser) {
		this.posicion = posicion;
		this.velocidadLaser = velocidadLaser;
		jbInit();
		//Se establece el cuerpo de la imagen.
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
	 * 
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

	/**
	 * @return the destruida
	 */
	public boolean isDestruida() {
		return destruida;
	}

	/**
	 * @param destruida the destruida to set
	 */
	public void setDestruida(boolean destruida) {
		this.destruida = destruida;
	}

	/*
	 ********************************************************************************************** 
	 */

	// Emisor. La fuente de sucesos (source)
	//private Vector bombaListeners = new Vector();
	private BombaListener bombaListener; // un único oyente (la partida)

	public synchronized void addBombaListener(BombaListener listener) {
		//bombaListeners.addElement(listener);
		bombaListener = listener;
	}
	public synchronized void removebombaListener(BombaListener listener) {
		 //mutanteListeners.removeElement(listener);
		bombaListener = null;
	}
	private void notificarCambio(BombaEvent event) {
		/*Vector lista;
		synchronized (this) {
			lista = (Vector) bombaListeners.clone();
		}
		for (int i = 0; i < lista.size(); i++) {
			BombaListener listener = (BombaListener) lista.elementAt(i);
			listener.enteradoBombaLanzada(event);
		}*/
		bombaListener.enteradoBombaLanzada(event);
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Metodo que añade al contexto de buffer lo que se quiere dibujar.
	 * @param contexto
	 */
	public void dibujar(Graphics2D  contexto) {
		contexto.drawImage(imagen, posicion.getVerticeSI().getCoordenadaX(), posicion.getVerticeSI().getCoordenadaY(), imagen.getWidth(), imagen.getHeight(), null);
	}

	@Override
	public void enteradoMarcianoMutado(EventObject e) {
		if (e instanceof MutanteEvent) {
			disparate((Marciano)e.getSource());
		}
	}

	/*
	 * Lanzamiento automático de la bomba.
	 * @param mutante
	 */
	private void disparate(Marciano mutante) {
		Posicion posicion = new Posicion(
				getPosicion().getCentroArriba().getCoordenadaX(), 
				getPosicion().getVerticeSD().getCoordenadaY()); 
		bomba = new Bomba(velocidadLaser/3, posicion, mutante);
		notificarCambio(new BombaEvent(this, bomba)); // notifica a la partida para que la pueda dibujar
		bomba.start();
	}

	/**
	 * Sólo puede haber un laser en pantalla. 
	 * @param marcianos
	 * @return
	 */
	public Laser disparar(List<Marciano> marcianos) {
		if (laser == null || !laser.isEnPantalla()) {
			Posicion posicion = new Posicion(
					getPosicion().getCentroArriba().getCoordenadaX(), 
					getPosicion().getVerticeSD().getCoordenadaY()); 
			laser = new Laser(velocidadLaser, posicion, marcianos);
			laser.start();
		}
		return laser;
	}

	/**
	 * Método que cambia la posición a la derecha si es válida.
	 */
	public void derecha() {
		if (PropiedadVentana.isDentroVentana(posicion, Direccion.DERECHA))
			posicion.setCoordenadaX((posicion.getCoordenadaX() + COEFICIENTE_MOVIMIENTO));
	}

	/**
	 * Método que cambia la posición a la izquierda si es válida.
	 */
	public void izquierda() {
		if (PropiedadVentana.isDentroVentana(posicion, Direccion.IZQUIERDA))
			posicion.setCoordenadaX(posicion.getCoordenadaX() - COEFICIENTE_MOVIMIENTO);
	}

}
