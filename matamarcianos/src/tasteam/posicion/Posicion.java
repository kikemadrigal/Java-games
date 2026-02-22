/**
 * Clase Posicion.
 */
package tasteam.posicion;

/**
 * La posición viene dada por los cuatro vértices del rectángulo (cuerpo del componente).
 * Asi que para cada posición X e Y se obtiene las cuatro coordenadas de los vértices del cuerpo del elemento.
 * @author TAS-Team
 *
 */
public class Posicion {
	/**
	 * Coordenada X del vértice superior izquierdo.
	 */
	private int coordenadaX;
	/**
	 * Coordenada Y del vértice superior izquierdo.
	 */
	private int coordenanaY;
	/**
	 * Ancho de su imagen.
	 */
	private int ancho;
	/**
	 * Alto de su imagen.
	 */
	private int alto;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Constructor de la posición a partir de X e Y. 
	 * @param coordenada en el eje X
	 * @param coordenada en el eje Y
	 */
	public Posicion(int coordenadaX, int coordenadaY) {
		this.coordenadaX = coordenadaX;
		this.coordenanaY = coordenadaY;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Consulta la coordenada X
	 * @return la coordenada X
	 */
	public int getCoordenadaX() {
		return coordenadaX;
	}

	/**
	 * Establece la coordenada X
	 * @param coordenadaX
	 */
	public void setCoordenadaX(int coordenadaX) {
		this.coordenadaX = coordenadaX;
	}

	/**
	 * Consulta la coordenada Y 
	 * @return la coordenada Y
	 */
	public int getCoordenadaY() {
		return coordenanaY;
	}

	/**
	 * Establece la coordenada Y
	 * @param coordenadaY
	 */
	public void setCoordenadaY(int coordenadaY) {
		this.coordenanaY = coordenadaY;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * 
	 * @param posicion
	 */
	public void setPosicion(Posicion posicion) {
		this.coordenadaX = posicion.getCoordenadaX();
		this.coordenanaY = posicion.getCoordenadaY();
	}

	/**
	 * Método que se utiliza para darle a una posición el cuerpo del elemento y
	 * así poder obtener los 4 vértices del rectangulo que forma el elemento.
	 * @param ancho del componente
	 * @param alto del componente
	 */
	public void setCuerpo(int ancho, int alto) {
		this.ancho = ancho; 
		this.alto = alto; 
	}

	/*
	 ********************************************************************************************** 
	 */


	public Posicion getCentroArriba() {
		return new Posicion(coordenadaX + ancho/3, coordenanaY);
	}

	public Posicion getCentroImagen() {
		return new Posicion(coordenadaX + ancho/2, coordenanaY + alto/2);
	}

	/**
	 * 
	 * @return el vértice Superior Izquierdo (SI)
	 */
	public Posicion getVerticeSI() {
		return new Posicion(coordenadaX, coordenanaY);		
	}

	/**
	 * 
	 * @return el vértice Superior Derecho (SD)
	 */
	public Posicion getVerticeSD() {
		return new Posicion(coordenadaX + ancho, coordenanaY);		
	}

	/**
	 * 
	 * @return el vértice Inferior Izquierdo (II)
	 */
	public Posicion getVerticeII() {
		return new Posicion(coordenadaX, coordenanaY + alto);		
	}

	/**
	 * 
	 * @return el vértice Inferior Derecho (ID)
	 */
	public Posicion getVerticeID() {
		return new Posicion(coordenadaX + ancho, coordenanaY + alto);		
	}


}
