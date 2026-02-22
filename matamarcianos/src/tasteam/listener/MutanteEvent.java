/**
 * Clase MutanteEvent.
 */
package tasteam.listener;

import java.util.EventObject;

/**
 * Clase para instanciar el suceso de un marciano mutado.
 * @author TAS-Team
 *
 */
public class MutanteEvent extends EventObject {

	private static final long serialVersionUID = 1L;

	/**
	 * Constructor con la fuente del evento.
	 * @param source
	 */
	public MutanteEvent(Object source) {
		super(source);
	}

}
