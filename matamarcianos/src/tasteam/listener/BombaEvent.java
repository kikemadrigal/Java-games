/**
 * Clase BombaEvent.
 */
package tasteam.listener;

import java.util.EventObject;

import tasteam.componentes.Bomba;

/**
 * Clase para instanciar el suceso de una bomba lanzada.
 * @author TAS-Team
 *
 */
public class BombaEvent extends EventObject {

	private static final long serialVersionUID = 1L;

	/**
	 * La bomba que se lanza.
	 */
	private Bomba bomba;

	/**
	 * Constructor con la fuente del evento y la bomba.
	 * @param source
	 * @param bomba
	 */
	public BombaEvent(Object source, Bomba bomba) {
		super(source);
		this.bomba = bomba;
	}

	/**
	 * @return the bomba
	 */
	public Bomba getBomba() {
		return bomba;
	}

}
