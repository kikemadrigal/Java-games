/**
 * Interfaz MutanteListener.
 */
package tasteam.listener;

import java.util.EventListener;
import java.util.EventObject;

/**
 * Las clases que se quieran enterar de que un marciano ha mutado tendrán que implementar esta interfaz.
 * @author TAS-Team
 *
 */
public interface MutanteListener extends EventListener {
	public void enteradoMarcianoMutado(EventObject e);
}
