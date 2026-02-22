/**
 * Enumerado Direccion.
 */
package tasteam.posicion;

import java.util.Random;

/**
 * Tipos de movimientos que pueden realizar los elementos del juego. 
 * Contiene métodos estáticos para mover los elementos.
 * @author TAS-Team
 *
 */
public enum Direccion {
	ARRIBA, ABAJO, DERECHA, IZQUIERDA, 
	ARRIBA_DERECHA, ABAJO_DERECHA, ARRIBA_IZQUIERDA, ABAJO_IZQUIERDA;

	/**
	 * Método que devuelve la posición después de realizar el movimiento en una dirección.
	 * @param posicion
	 * @param velocidad
	 * @param direccion
	 * @return
	 */
	public static Posicion mover(Posicion posicion, int velocidad, Direccion direccion) {
		if (direccion.equals(ARRIBA))
			return new Posicion(posicion.getCoordenadaX(), posicion.getCoordenadaY() - velocidad);

		if (direccion.equals(ABAJO))
			return new Posicion(posicion.getCoordenadaX(), posicion.getCoordenadaY() + velocidad);

		if (direccion.equals(DERECHA))
			return new Posicion(posicion.getCoordenadaX() + velocidad, posicion.getCoordenadaY());

		if (direccion.equals(IZQUIERDA))
			return new Posicion(posicion.getCoordenadaX() - velocidad, posicion.getCoordenadaY());

		if (direccion.equals(ARRIBA_DERECHA)) // ALEATORIO4 = arriba-derecha
			return new Posicion(posicion.getCoordenadaX() + new Random().nextInt(velocidad), 
					posicion.getCoordenadaY() - new Random().nextInt(velocidad));

		if (direccion.equals(ABAJO_DERECHA)) // ALEATORIO3 = abajo-derecha
			return new Posicion(posicion.getCoordenadaX() + new Random().nextInt(velocidad), 
					posicion.getCoordenadaY() + new Random().nextInt(velocidad));

		if (direccion.equals(ARRIBA_IZQUIERDA)) // ALEATORIO2 = arriba-izquierda
			return new Posicion(posicion.getCoordenadaX() - new Random().nextInt(velocidad), 
					posicion.getCoordenadaY() - new Random().nextInt(velocidad));

		if (direccion.equals(ABAJO_IZQUIERDA)) // ALEATORIO1 = abajo-izquierda
			return new Posicion(posicion.getCoordenadaX() - new Random().nextInt(velocidad), 
					posicion.getCoordenadaY() + new Random().nextInt(velocidad));

		return posicion;
	}

	/**
	 * Método para que la bomba se mueva en dirección del marciano.
	 * @param posicionBomba
	 * @param posicionMarciano
	 * @param velocidad
	 * @return una posición más cercana al marciano
	 */
	public static Posicion perseguir(Posicion posicionBomba, Posicion posicionMarciano, int velocidad) {
		int coordenadaX;
		int coordenadaY;

		//Se compureba si la coordenada X del objetivo está a la izquierda o derecha
		if (posicionBomba.getCoordenadaX() < posicionMarciano.getCoordenadaX())
			coordenadaX = posicionBomba.getCoordenadaX() + velocidad;
		else
			coordenadaX = posicionBomba.getCoordenadaX() - velocidad;

		if (posicionBomba.getCoordenadaY() < posicionMarciano.getCoordenadaY())
			coordenadaY = posicionBomba.getCoordenadaY() + velocidad;
		else
			coordenadaY = posicionBomba.getCoordenadaY() - velocidad;

		return new Posicion(coordenadaX, coordenadaY);
	}

	/**
	 * Método para cambiar la dirección de los marcianos.
	 * @return una dirección de las que están disponibles en el enumerado
	 */
	public static Direccion cambiarDireccion() {
		Direccion[] direccion = Direccion.values();
		int n = new Random().nextInt(direccion.length); 

		return direccion[n];
	}

}
