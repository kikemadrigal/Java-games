/**
 * Clase DobleBuffer.
 */
package tasteam.ventana;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * Clase para obtener la información necesaria para aplicar la técnica gráfica del doble buffer.
 * @author TAS-Team
 *
 */
public class DobleBuffer {
	//Estructuras para crear la técnica del doble buffer.
	private BufferedImage buffer = null;
	private Graphics2D contexto = null;

	/**
	 * Constructor que almacena en contexto el contexto del buffer.
	 */
	public DobleBuffer() {
		GraphicsConfiguration gc; // configuración de la pantalla
		GraphicsDevice sd; // dispositivo de pantalla

		//Se almacena la tarjeta grafica.
		sd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();

		//Obtenemos la configuración.
		gc = sd.getDefaultConfiguration();

		//Se crea el buffer compatible.
		this.buffer = gc.createCompatibleImage(PropiedadVentana.ANCHO, PropiedadVentana.ALTO, Transparency.BITMASK);

		this.contexto = buffer.createGraphics();
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * 
	 * @return
	 */
	public Graphics2D getContexto() {
		return contexto;
	}

	/**
	 * 
	 * @return
	 */
	public BufferedImage getBuffer() {
		return this.buffer;
	}

}
