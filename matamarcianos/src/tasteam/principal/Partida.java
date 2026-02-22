/**
 * Clase Partida.
 */
package tasteam.principal;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import tasteam.listener.*;
import tasteam.posicion.Posicion;
import tasteam.componentes.*;
import tasteam.ventana.*;

/**
 * Clase principal que simula la partida y que contiene el m�todo main.
 * @author TAS-Team
 *
 */
public class Partida extends Canvas implements KeyListener, NaveListener, BombaListener {

	private static final long serialVersionUID = 1L;

	/**
	 * Ancho de la ventana del juego.
	 */
	private final static int ANCHO = 700;
	/**
	 * Alto de la ventana del juego.
	 */
	private final static int ALTO = 700;
	/**
	 * Variables para realizar la t�cnica de doble buffer.
	 */
	private final BufferedImage buffer;
	/**
	 * Contexto para dibujar los componentes.
	 */
	private final Graphics2D contexto;
	/**
	 * Variables para almacenar los distintos elementos de la partida.
	 */
	private Ventana ventana;
	/**
	 * La nave nodriza.
	 */
	private NaveNodriza naveNodriza;
	/**
	 * La nave a pilotar.
	 */
	private Nave nave;
	/**
	 * Laser que dispara la nave.
	 */
	private Laser laser;
	/**
	 * Lista de marcianos en curso.
	 */
	private List<Marciano> marcianos;
	/**
	 * Lista de disparos en curso.
	 */
	private List<Disparo> disparos;
	/**
	 * Variable para establecer la velocidad del Laser, tambi�n la de la bomba.
	 */
	private int velocidadLaser;
	/**
	 * Variable para saber cuando es el fin de partida.
	 */
	private boolean finPartida = false;
	/**
	 * Vidas que tiene la nave.
	 */
	private int vidas;
	/**
	 * Puntuaci�n obtenida al destruir marcianos.
	 */
	private int score = 0;
	/**
	 * Lista de bombas en curso. 
	 */
	private List<Bomba> bombas;

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Una partida se crea con la velocidad del disparo, la velocidad del juego y el n�mero de vidas.
	 * @param velocidadLaser
	 * @param velocidadJuego
	 * @param vidas
	 */
	public Partida(int velocidadLaser, int velocidadJuego, int vidas) {

		this.vidas = vidas;
		this.velocidadLaser = velocidadLaser;

		//Se crean las listas.
		this.marcianos = new LinkedList<Marciano>();
		this.disparos = new LinkedList<Disparo>();
		this.bombas = new LinkedList<Bomba>();

		//La partida se registra como oyente del teclado.
		addKeyListener(this);

		//Se crea el tama�o de la ventana: ANCHO y ALTO
		new PropiedadVentana(ANCHO, ALTO, velocidadJuego);

		//////////////////////SE CREA LAS CARACTERISTICAS DE LA VENTANA//////////////////////////
		//fijamos los l�mites de la ventana.
		this.setBounds(0, 0, PropiedadVentana.ANCHO, PropiedadVentana.ALTO);
		//crea la ventana.
		JFrame ventana = new JFrame("Matamarcianos: La rebeli�n de los marcianos");
		//Obtenemos el panel de la ventana. Para a�adir.
		JPanel panel = (JPanel) ventana.getContentPane();
		//Cerrar cuando se pulse el bot�n.
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		//Se establece el lienzo con el mismo tama�o de la ventana.
		panel.setPreferredSize(new Dimension(PropiedadVentana.ANCHO, PropiedadVentana.ALTO));
		//Se liga al panel nuestro lienzo.
		panel.add(this);	//Se liga al panel nuestro lienzo.
		//Se establece el borde.
		ventana.setBounds(0, 0, PropiedadVentana.ANCHO, PropiedadVentana.ALTO);
		//No se redimensiona, es un juego.
		ventana.setResizable(false);
		//Se declara visible.
		ventana.setVisible(true);
		//La ventana emergente y seleccionada
		this.requestFocus();	

		/////////////////////////SE CREA EL DOBLE BUFFER////////////////////////////////
		//Se crea el contexto donde se imprimir� por pantalla.
		//Se crea el un buffer auxiliar (doble buffering). Se obtiene el buffer y el contxto.
		DobleBuffer dobleBuffer = new DobleBuffer();
		this.buffer = dobleBuffer.getBuffer();
		this.contexto = dobleBuffer.getContexto();
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * @return the velocidadLaser
	 */
	public int getVelocidadLaser() {
		return velocidadLaser;
	}

	/**
	 * @return the disparos
	 */
	public List<Disparo> getDisparos() {
		return disparos;
	}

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
	public boolean isFinPartida() {
		return finPartida;
	}

	/**
	 * 
	 * @return the marcianos
	 */
	public List<Marciano> getMarcianos() {
		return marcianos;
	}

	/**
	 * 
	 * @param i
	 */
	public void aumentarScore(int i) {
		score += i;
	}

	/**
	 * @return the nave
	 */
	public Nave getNave() {
		return nave;
	}

	/**
	 * @param nave the nave to set
	 */
	public void setNave(Nave nave) {
		this.nave = nave;
	}

	/**
	 * @return the naveNodriza
	 */
	public NaveNodriza getNaveNodriza() {
		return naveNodriza;
	}

	/**
	 * @param naveNodriza the naveNodriza to set
	 */
	public void setNaveNodriza(NaveNodriza naveNodriza) {
		this.naveNodriza = naveNodriza;
	}

	/**
	 * @return the ventana
	 */
	public Ventana getVentana() {
		return ventana;
	}

	/**
	 * @param ventana the ventana to set
	 */
	public void setVentana(Ventana ventana) {
		this.ventana = ventana;
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * M�todo paint.
	 */
	@Override
	public void paint(Graphics g) {
		//Se pasa el buffer. T�cnica del Doble Buffer.
		g.drawImage(buffer, 0, 0, this);
	}

	/**
	 * Se redefine el m�todo update para evitar pantallazos.
	 */
	@Override
	public void update(Graphics g) {
		paint(g);
	}

	/**
	 * Metodo para a�adir al contexto todo lo que se tenga que dibujar y despu�s llama al repaint.
	 */
	public void dibujar() {
		//Se dibuja aquello que es siempre fijo.
		contexto.drawImage(ventana.getImagen(), 0, 0, PropiedadVentana.ANCHO, PropiedadVentana.ALTO, null);
		ventana.dibujar(contexto);
		naveNodriza.dibujar(contexto);

		//Se dibuja la nave si no es fin de partida.
		//Para que cuando termine la partida la nave no est� en la �ltima imagen.
		if (!finPartida)
			nave.dibujar(contexto);
		else
			finDePartida();

		//Si el laser se ha disparado (s�lo uno a la vez)
		if (laser != null && laser.isEnPantalla())
			laser.dibujar(contexto);

		// Recorrer lista de marcianos: se dibuja si est� en pantalla o sino se borra de la lista.
		synchronized (marcianos) {
			Iterator<Marciano> it = marcianos.iterator();
			while (it.hasNext()) {
				Marciano marciano = it.next();
				if (marciano.isEnPantalla()) {
					marciano.dibujar(contexto);
				} else {
					if (marciano.getEstado() == EstadoMarciano.NORMAL)
						aumentarScore(10);
					else
						aumentarScore(20);
					it.remove();
				}
			}
		}
		// Recorrer lista de bombas: se dibuja si est� en pantalla o sino se borra de la lista.
		synchronized (bombas) {
			Iterator<Bomba> it = bombas.iterator();
			while (it.hasNext()) {
				Bomba bomba = it.next();
				if (bomba.isEnPantalla()) {
					bomba.dibujar(contexto);
				} else {
					it.remove();
				}
			}
		}
		// Recorrer lista de disparos: se dibuja si est� en pantalla o sino se borra de la lista.
		synchronized (disparos) {
			Iterator<Disparo> it = disparos.iterator();
			while (it.hasNext()) {
				Disparo disparo = it.next();
				if (disparo.isEnPantalla()) {
					disparo.dibujar(contexto);
					// la partida es oyente de los disparos, por si alcanzan a la nave
					disparo.addNaveListener(this);
				} else {
					it.remove();
				}
			}
		}

		//Se dibuja el marcador.
		dibujarMarcador();

		//Se pinta.
		repaint();
	}

	/**
	 * M�todo para dibujar el marcador: el tiempo y la puntuaci�n.
	 */
	public void dibujarMarcador() {
		contexto.setColor(Color.WHITE);
		contexto.drawString("Lives: ", 600, 660);
		contexto.drawString(String.valueOf(vidas), 650, 660);
		contexto.drawString("Score: ", 500, 660);
		contexto.drawString(String.valueOf(score), 550, 660);
	}

	/**
	 * M�todo para dibujar el final de la partida.
	 */
	public void finDePartida() {
		contexto.setColor(Color.WHITE);
		contexto.drawString("Game Over", PropiedadVentana.ALTO/2, PropiedadVentana.ANCHO/2);
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Se capturan las teclas.
	 * Interfaz KeyListener.
	 */
	@Override
	public void keyPressed(KeyEvent e) {
		if (isFinPartida())
			throw new IllegalStateException("La partida est� finalizada");

		switch (e.getKeyCode()) {
			case KeyEvent.VK_UP : 
				laser = nave.disparar(marcianos);
				break;
			case KeyEvent.VK_LEFT : 
				nave.izquierda();
				break;
			case KeyEvent.VK_RIGHT : 
				nave.derecha();
				break;
			case KeyEvent.VK_DOWN :
				break;
		}
	}

	//M�todos de la interfaz KeyListener.
	@Override
	public void keyReleased(KeyEvent e) {}
	@Override
	public void keyTyped(KeyEvent e) {}

	/**
	 * Nos enteramos de que un disparo ha alcanzado a la nave.
	 */
	@Override
	public void enteradoNaveAlcanzada(EventObject e) {
		if (isFinPartida()) return;

		//Si se ha destruido la nave.
		if (e instanceof NaveEvent) {
			if (--vidas == 0) {
				finPartida = true;
				nave.setDestruida(true);
				removeKeyListener(this);
			}
		} 
	}

	/**
	 * Nos enteramos de que la nave ha lanzado una bomba.
	 * Hay que manejar una lista porque pueden dispararse varias en poco tiempo.
	 */
	@Override
	public synchronized void enteradoBombaLanzada(EventObject e) {
		if (e instanceof BombaEvent) {
			bombas.add(((BombaEvent) e).getBomba());
		}
	}

	/*
	 ********************************************************************************************** 
	 */

	/**
	 * Programa principal.
	 */
	public static void main(String[] args) {
		int VELOCIDAD_LASER = 40, VELOCIDAD_JUEGO = 50, VIDAS = 10;
		int MARCIANOS = 5, VELOCIDAD_MAXIMA = 8, ESPERA = 2; 

		//Se crea la ventana. Se carga la imagen.
		Ventana ventana = new Ventana();

		//Se crea la partida.
		Partida partida = new Partida(VELOCIDAD_LASER, VELOCIDAD_JUEGO, VIDAS);

		//Se crea la ventana. Se carga la imagen.
		partida.setVentana(ventana);

		//Se crea la nave Nodriza
		partida.setNaveNodriza(new NaveNodriza(new Posicion(0,0)));

		//Se crea la nave
		Posicion posicionNave = new Posicion(PropiedadVentana.ANCHO/2, PropiedadVentana.ALTO-120);
		partida.setNave(new Nave(posicionNave, partida.getVelocidadLaser()));
		partida.getNave().addBombaListener(partida); // para enterarse de las bombas lanzadas

		//Se crea un hilo para ir lanzando los marcianos
		LanzaMarcianos lanzaMarcianos = new LanzaMarcianos(partida, MARCIANOS, VELOCIDAD_MAXIMA, ESPERA);
		lanzaMarcianos.start();

		//Se dibujan los elementos de la partida
		while (!partida.isFinPartida()) {
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {}
			partida.dibujar();
		}
	}

}
