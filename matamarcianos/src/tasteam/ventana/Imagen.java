/**
 * Clase Imagen.
 */
package tasteam.ventana;

import javax.imageio.*;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;

/**
 * Clase para cargar la imagen de los distintos elementos.
 * @author TAS-Team
 *
 */
public class Imagen {
	/**
	 * Directorio base de las imágenes.
	 */
	private final static String BASE = "/imagenes/";
	/**
	 * Buffer para cargar la imagen.
	 */
	private BufferedImage imagen = null;

	/**
	 * Constructor que a partir de una url de una foto la carga y la almacena en imagen.
	 * @param rutaImagen
	 */
	public Imagen(String rutaImagen) {
		try {
			URL url = getClass().getResource(BASE + rutaImagen);
			if (url == null)
				System.out.println("No hay url");
			imagen = ImageIO.read(url);
		} catch (IOException e) {
			System.out.println("Fallo al cargar la imagen");
		}
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * 
	 * @return
	 */
	public BufferedImage getImagen() {
		return imagen;
	}

	/**
	 * 
	 * @param nombre
	 * @return
	 */
	public BufferedImage Convertir (String nombre) {
		BufferedImage fuente = null; //imagen original leída del disco
		BufferedImage imageconv = null; //imagen resultante después de la conversión
		//leer imagen del disco como BufferedImage
		try {
			//Obtener la dirección URL donde está la imagen
			URL url = getClass().getResource(nombre);
			if (url == null)
				System.out.println("no hay url");
			fuente = ImageIO.read(url);
		} catch (IOException e) {
			System.out.println("fallo al cargar");
		}
		//Convertir la imagen
		GraphicsConfiguration gc; //Configuración de la pantalla
		GraphicsDevice sd; //Dispositivo de pantalla
		//Obtener la configuración
		sd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		gc = sd.getDefaultConfiguration();
		//Crear la imagen convertida vacía con el contexto de la pantalla
		imageconv = gc.createCompatibleImage(fuente.getWidth(), fuente.getHeight(), Transparency.BITMASK);
		//Copiar la imagen fuente en la imagen convertida
		imageconv.getGraphics().drawImage(fuente, 0, 0, null);
		return (imageconv);
	}

}
