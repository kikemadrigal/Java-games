/**
 * Interfaz BombaListener.
 */
package tasteam.listener;

import java.util.EventListener;
import java.util.EventObject;

/**
 * Las clases que se quieran enterar de que la nave ha lanzado una bomba tendrán que implementar esta interfaz.
 * @author TAS-Team
 *
 */
public interface BombaListener extends EventListener {
	public void enteradoBombaLanzada(EventObject e);
}
