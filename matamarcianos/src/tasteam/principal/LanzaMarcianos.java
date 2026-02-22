/**
 * Clase LanzaMarcianos.
 */
package tasteam.principal;

import java.util.Random;
import tasteam.posicion.*;
import tasteam.componentes.Marciano;

/**
 * Clase para lanzar los marcianos de la partida. 
 * Se ha creado como hilo para que el programa principal s—lo estŽ ocupado con el bucle de imprimir el contexto.
 * @author TAS-Team
 *
 */
public class LanzaMarcianos extends Thread {
	/**
	 * Partida en la que tiene que lanzar los marcianos.
	 */
	private Partida partida;
	/**
	 * Número de marcianos que se va ha ver en la pantalla como máximo.
	 */
	private int numeroMarcianos;
	/**
	 * Número de posiciones máxima en puntos que se van a mover los marcianos.
	 */
	private int velocidadMaxima;
	/**
	 * Tiempo de espera entre cada lanzamiento de los marcianos.
	 */
	private int tiempoEspera;

	/**
	 * Constructor para lanzar los marcianos.
	 * @param partida de donde se tienen que lanzar
	 * @param numeroMarcianos que se tiene que se van ha lanzar
	 * @param velocidadMaxima del moviminetos de los marcianos
	 * @param tiempoEspera entre lanzar un marciano y otro.
	 */
	public LanzaMarcianos(Partida partida, int numeroMarcianos, int velocidadMaxima, int tiempoEspera) {
		this.partida = partida;
		this.numeroMarcianos = numeroMarcianos;
		this.velocidadMaxima = velocidadMaxima;	
		this.tiempoEspera = tiempoEspera*1000;
	}

	/**
	 * Método run que ejecuta el hilo, hasta que termine la partida. Se van lanzando los marcianos.
	 */
	public void run() {
		while (!partida.isFinPartida()) {
			if (partida.getMarcianos().size() < numeroMarcianos) {
				try {
					sleep(tiempoEspera);
				} catch (InterruptedException e) {}
				//Se crea un marciano que sale de la nave, con una dirección aleatoria y con una velocidad aleatoria (como máxima la establecida)
				Marciano marciano = new Marciano(new Random().nextInt(velocidadMaxima)+2, new Posicion(200,60), Direccion.cambiarDireccion(), partida.getNave(), partida.getDisparos());
				marciano.addMutanteListener(partida.getNave()); // la nave es oyente del marciano, por si muta
				partida.getMarcianos().add(marciano);
				marciano.start();
			}
		}
	}

}
