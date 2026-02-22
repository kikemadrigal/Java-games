/**
 * Clase NaveEvent.
 */
package tasteam.listener;

import java.util.EventObject;

/**
 * Clase para instanciar el suceso de la nave alcanzada.
 * @author TAS-Team
 *
 */
public class NaveEvent extends EventObject {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor con la fuente del evento.
	 * @param fuente
	 */
	public NaveEvent(Object fuente) {
		super(fuente);
	}

}
