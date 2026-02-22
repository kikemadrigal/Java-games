/**
 * Clase Marciano.
 */
package tasteam.componentes;

import java.util.*;

import tasteam.listener.*;
import tasteam.posicion.*;
import tasteam.ventana.Imagen;
import tasteam.ventana.PropiedadVentana;

/**
 * Clase que representa los marcianos de la partida.
 * Se ejecuta mediante hilos (hereda de Thread).
 * @author TAS-Team
 *
 */
public class Marciano extends Generico implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * Nombre de la imagen del componente.
	 */
	private final static String IMAGEN = "marciano.png";
	/**
	 * Nombre de la imagen del componente mutado.
	 */
	private final static String IMAGEN2 = "mutante.png";
	/**
	 * Máximo del rango para la generación de números aleatorios para la mutación.
	 */
	private final static int TIMES_TO_MUTE = 300;
	/**
	 * Número de movimientos para la mutación.
	 */
	private int timesToMute;
	/**
	 * Dirección en la que se mueve.
	 */
	private Direccion direccion;
	/**
	 * Para llevar el número de movimiento que hace.
	 */
	private int movimientos = 0;
	/**
	 * Referencia a la nave objetivo (de Partida).
	 */
	private Nave nave;
	/**
	 * Estado: normal o mutante.
	 */
	private EstadoMarciano estado;
	/**
	 * Referencia a la lista de disparos (de Partida).
	 */
	private List<Disparo> disparos; 
	/**
	 * Para saber cuando hay que destruir el marciano. Salir del método run. 
	 */
	private boolean destruido = false;
	/**
	 * Para saber si el marciano esta disparando.
	 */
	private Disparo disparo;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor sin argumentos.
	 */
	public Marciano() {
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
	 * @param direccion
	 * @param nave
	 * @param disparos
	 */
	public Marciano(int velocidad, Posicion posicion, Direccion direccion, Nave nave, List<Disparo> disparos) {
		super(velocidad);
		this.direccion = direccion;
		this.nave = nave;
		this.disparos = disparos;
		this.estado = EstadoMarciano.NORMAL;
		jbInit();
		setPosicion(posicion);
		this.timesToMute = new Random().nextInt(TIMES_TO_MUTE);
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
	 * @return the timesToMute
	 */
	public int getTimesToMute() {
		return timesToMute;
	}

	/**
	 * @param timesToMute the timesToMute to set
	 */
	public void setTimesToMute(int timesToMute) {
		this.timesToMute = timesToMute;
	}

	/**
	 * @return the direccion
	 */
	public Direccion getDireccion() {
		return direccion;
	}

	/**
	 * @param direccion the direccion to set
	 */
	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
	}

	/**
	 * @return the movimientos
	 */
	public int getMovimientos() {
		return movimientos;
	}

	/**
	 * @param movimientos the movimientos to set
	 */
	public void setMovimientos(int movimientos) {
		this.movimientos = movimientos;
	}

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

	/**
	 * @return the estado
	 */
	public EstadoMarciano getEstado() {
		return estado;
	}

	/**
	 * @param estado the estado to set
	 */
	public void setEstado(EstadoMarciano estado) {
		this.estado = estado;
	}

	/**
	 * @return the disparos
	 */
	public List<Disparo> getDisparos() {
		return disparos;
	}

	/**
	 * @param disparos the disparos to set
	 */
	public void setDisparos(List<Disparo> disparos) {
		this.disparos = disparos;
	}

	/**
	 * @return the destruido
	 */
	public boolean isDestruido() {
		return destruido;
	}

	/**
	 * @param destruido the destruido to set
	 */
	public void setDestruido(boolean destruido) {
		this.destruido = destruido;
	}

	/**
	 * @return the disparo
	 */
	public Disparo getDisparo() {
		return disparo;
	}

	/**
	 * @param disparo the disparo to set
	 */
	public void setDisparo(Disparo disparo) {
		this.disparo = disparo;
	}

	/*
	 ********************************************************************************************** 
	 */

	// Emisor. La fuente de sucesos (source)
	//private Vector mutanteListeners = new Vector();
	private MutanteListener mutanteListener; // un único oyente (la nave)

	public synchronized void addMutanteListener(MutanteListener listener) {
		//mutanteListeners.addElement(listener);
		mutanteListener = listener;
	}
	public synchronized void removeMutanteListener(MutanteListener listener) {
		 //mutanteListeners.removeElement(listener);
		mutanteListener = null;
	}
	private void notificarCambio(MutanteEvent event) {
		/*Vector lista;
		synchronized (this) {
			lista = (Vector) mutanteListeners.clone();
		}
		for (int i = 0; i < lista.size(); i++) {
			MutanteListener listener = (MutanteListener) lista.elementAt(i);
			listener.enteradoMarcianoMutado(event);
		}*/
		mutanteListener.enteradoMarcianoMutado(event);
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Método para destruir un marciano.
	 * Se hace en exclusión mutua para no tener problemas de concurrencia al eliminar el marciano de la lista.
	 */
	public void destruir() {
		setDestruido(true);
		setEnPantalla(false);
	}

	/**
	 * Método run que ejecuta el hilo, hasta que termine la partida o que finalice ya 
	 * sea por que sale de la partida o por que ha sido eliminado.
	 */
	public void run() {
		Posicion aux;
		int velocidadDisparo = new Random().nextInt(getVelocidad()); 
		while (!isDestruido() && !nave.isDestruida()) {
			velocidadDisparo--;
			try{
				Thread.currentThread();
				Thread.sleep(PropiedadVentana.VELOCIDAD_MOVIMIENTO);
			} catch (InterruptedException e) {}

			//Se obtiene la proxima posición y se comprueba si es válida. Si lo es se establece como la nueva posición.
			aux = Direccion.mover(getPosicion(), getVelocidad(), direccion);
			aux.setCuerpo(getImagen().getWidth(), getImagen().getHeight());
			if (PropiedadVentana.isDentroVentanaMarcianos(aux, direccion)) {
				getPosicion().setPosicion(aux);
			} else{
				direccion = Direccion.cambiarDireccion();
			}

			// se pregunta por el estado...
			if (estado == EstadoMarciano.NORMAL) {
				movimientos++;
				if (movimientos == timesToMute) { // si es hora de mutar...
					estado = EstadoMarciano.MUTANTE;
					setImagen((new Imagen(IMAGEN2)).getImagen());
					// AHORA HAY QUE NOTIFICAR LA MUTACION A LA NAVE!!!
					MutanteEvent event = new MutanteEvent(this);
					notificarCambio(event);
				}
			}

			if (velocidadDisparo <= 0) {
				if (disparo == null || !disparo.isEnPantalla()) {
					disparo = new Disparo(10, new Posicion(getPosicion().getCentroImagen().getCoordenadaX(), 
							getPosicion().getCentroImagen().getCoordenadaY()), nave);
					disparos.add(disparo);
					disparo.start();
				}
				velocidadDisparo = new Random().nextInt(getVelocidad());
			}		
		}		
	}

}
