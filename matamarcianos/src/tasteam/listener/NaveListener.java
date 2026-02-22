/**
 * Interfaz NaveListener.
 */
package tasteam.listener;

import java.util.EventListener;
import java.util.EventObject;

/**
 * Las clases que se quieran enterar de que la nave ha sido alcanzada tendrán que implementar esta interfaz.
 * @author TAS-Team
 *
 */
public interface NaveListener extends EventListener {
	public void enteradoNaveAlcanzada(EventObject e);
}
