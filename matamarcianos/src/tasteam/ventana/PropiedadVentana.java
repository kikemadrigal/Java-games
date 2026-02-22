/**
 * Clase PropiedadVentana.
 */
package tasteam.ventana;

import tasteam.posicion.*;

/**
 * Clase para establecer las propiedades de la ventana de la partida.
 * @author TAS-Team
 *
 */
public class PropiedadVentana {
	/**
	 * Variable estática para indicar el ancho de la ventana.
	 */
	public static int ANCHO;
	/**
	 * Variable estática para indicar el alto de la vetana.
	 */
	public static int ALTO;
	/**
	 * Variable estática para llevar la velocidad de los elementos de la partida.
	 */
	public static int VELOCIDAD_MOVIMIENTO;
	/**
	 * Variable est‡tica para establecer el rectángulo de la parte de los marcianos.
	 */
	public static double ALTO_MARCIANOS;

	/**
	 * Constructor de las propiedades.
	 * @param ancho de la ventana
	 * @param alto de la ventana
	 * @param velocidadMovimiento de los elementos
	 * Saltos de coordenadas.
	 */
	@SuppressWarnings("static-access")
	public PropiedadVentana(int ancho, int alto, int velocidadMovimiento) {
		PropiedadVentana.ANCHO = ancho;
		this.ALTO = alto;
		this.ALTO_MARCIANOS = alto - alto * 0.3;	//Se calcula el alto del espacio de los marcianos.
		this.VELOCIDAD_MOVIMIENTO = velocidadMovimiento;
	}

	/**
	 * Método para saber si esta la posición dentro del espacio que tienen los marcianos para moverse. 
	 * @param posicion del elemento
	 * @param direccion a la que se mueve
	 * @return true si esta dentro, false  en caso contrario
	 */
	public static boolean isDentroVentanaMarcianos(Posicion posicion, Direccion direccion) {
		Posicion p = null;

		//Se obtiene los vértices a comprobar según la dirección en la que se mueve el elemento.
		if (direccion.equals(Direccion.ABAJO))
			p = posicion.getVerticeII();
		else if (direccion.equals(Direccion.ARRIBA))
			p = posicion.getVerticeSI();
		else if (direccion.equals(Direccion.DERECHA))
			p = posicion.getVerticeSD();
		else if (direccion.equals(Direccion.IZQUIERDA))
			p = posicion.getVerticeSI();
		else if (direccion.equals(Direccion.ARRIBA_IZQUIERDA) || 
				direccion.equals(Direccion.ABAJO_IZQUIERDA) || 
				direccion.equals(Direccion.ARRIBA_DERECHA) || 
				direccion.equals(Direccion.ABAJO_DERECHA))
			p = posicion.getCentroArriba();

		//Se controla se esta dentro de las propiedades de la ventana.
		if (p.getCoordenadaX() >= 0 && 
				p.getCoordenadaY() >= 0 && 
				p.getCoordenadaX() <= ANCHO && 
				p.getCoordenadaY() <= ALTO_MARCIANOS)
			return true;
		else
			return false;
	}

	/**
	 * Método para saber si la posición esta dentro de la ventana.
	 * @param posicion del elemento
	 * @param direccion a la que se mueve
	 * @return true si esta dentro, false en caso contrario
	 */
	public static boolean isDentroVentana(Posicion posicion, Direccion direccion) {
		Posicion p = null;

		if (direccion.equals(Direccion.ABAJO))
			p = posicion.getVerticeII();
		else if (direccion.equals(Direccion.ARRIBA))
			p = posicion.getVerticeSI();
		else if (direccion.equals(Direccion.DERECHA))
			p = posicion.getVerticeSD();
		else if (direccion.equals(Direccion.IZQUIERDA))
			p = posicion.getVerticeSI();

		if (p.getCoordenadaX() >= 0 && 
				p.getCoordenadaY() >= 0 && 
				p.getCoordenadaX() <= ANCHO && 
				p.getCoordenadaY() <= ALTO)
			return true;
		else
			return false;
	}

	/**
	 * Método para saber si dos posiciones estan juntas.
	 * Depende del cuerpo de cada posición.
	 * @param posicionObjetivo del objetivo
	 * @param posicionDisparo del diparo
	 * @return true si ha habido colisión, false en caso contrario
	 */
	public static boolean isColision(Posicion posicionObjetivo, Posicion posicionDisparo) {

		/*System.out.println("Posicion y del izquiera arriba de la nave: " + posicion.getPosicionY());
		System.out.println("Posicion y del izquierda abajo de la nave: " + posicion.getVerticeAbaI().getPosicionY());
		System.out.println("Posicion y de arriba izquierda del disparo: " + posicionDisparo.getVerticeArrI().getPosicionY());
		System.out.println("Posicion y de abajo izquierda del disparo: " + posicionDisparo.getVerticeAbaI().getPosicionY());*/
	
		//Se comprueba si la x esta entre la x del vertice izquierdo y del vértice derecho del elemento objetivo
		if (posicionDisparo.getCoordenadaX() >= posicionObjetivo.getCoordenadaX() && 
				posicionDisparo.getCoordenadaX() <= posicionObjetivo.getVerticeSD().getCoordenadaX())
			//Ahora se comprueba si la y esta entre el vértice de arriba y el de abajo del elemento objetivo.
			if (posicionDisparo.getCoordenadaY() >= posicionObjetivo.getVerticeSI().getCoordenadaY() && 
					posicionDisparo.getCoordenadaY() <= posicionObjetivo.getVerticeII().getCoordenadaY())
				return true;

		return false;
	}

}
