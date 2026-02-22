package Main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Transparency;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;

import entities.Background;
import entities.Enemy;
import entities.MotherShip;
import entities.Player;

public class Game extends Canvas implements KeyListener{
	private final BufferedImage bufferedImageGame;
	private final Graphics2D graphics2D;
	
	private Background background;
	private Player player;
	private MotherShip motherShip;
	private List<Enemy> enemies;
	
	//Control el juego
	private boolean isGameOver;
	public Game() {
		// TODO Auto-generated method stub
		setBounds(0,0,800,600); //Ajustar tama�o del Canvas (superficie del lienzo) 
		//Crear la ventana. Uno de los tipos de ventana es el JFrame 
		JFrame v = new JFrame("T�tulo de la Ventana"); 
		//Obtener el contenedor de la ventana 
		JPanel panel = (JPanel) v.getContentPane(); 
		//Capturar el evento de cerrar la ventana para que finalice la aplicaci�n 
		v.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		//Ajustar el tama�o del contenedor al del Canvas 
		panel.setPreferredSize(new Dimension(800,600)); 
		//Fijar un layout nulo (para que no se ordenen los objetos si los a�adimos con add 
		panel.setLayout(null); 
		//A�adimos el Canvas a la ventana 
		panel.add(this); //A�ade el Canvas al panel 
		//Ajustar el tama�o de la ventana al del Canvas 
		v.setBounds(0,0,800,600); 
		//Fijar algunas propiedades de la ventana 
		v.setResizable(false); 
		v.setVisible(true); //Muestra la ventana 
		//La ventana emergente y seleccionada
		this.requestFocus();	
	
		
		//Se a�ade al listener del key.
		addKeyListener(this);
		
		//Dispositivo de pantalla 
		GraphicsDevice sd=GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice(); 
		//Configuracion de la pantalla 
		GraphicsConfiguration gc=sd.getDefaultConfiguration(); 
		//Crear el bufferImageGame (buffer 1), este buffer solo lo utilizamos para aplicarselo al graphics2D del canvas padre
		bufferedImageGame =gc.createCompatibleImage(800, 600, Transparency.BITMASK); 
		//Con el contexto gr�fico del buffer (el 2 buffer) trabajaremos 
		graphics2D = bufferedImageGame.createGraphics(); 
		
		//Inicializamos los objetos
		this.background=new Background();
		this.player=new Player(350,400,5);
		this.motherShip=new MotherShip(200,10);
		this.enemies = new LinkedList<Enemy>();
		//System.out.println("la lista tiene "+enemies.size());
		//Enemy enemy1=new Enemy(100,100,4);
		//enemy1.start();
		//Enemy enemy2=new Enemy(150,100,4);
		//enemy2.start();
		//Enemy enemy3=new Enemy(200,100,4);
		//enemy3.start();
		//enemies.add(enemy1);
		//enemies.add(enemy2);
		//enemies.add(enemy3);
		



		//Control del juego
		isGameOver=false;


		

	}



	public List<Enemy> getListEnemies() {
		return enemies;
	}
	
	public void render() {
		//Limpiamos la pantalla
		//graphics2D.clearRect(0, 0, 800, 600);
		//Pintamos el fondo
		background.paint(graphics2D);
		//Pintamos al player
		player.paint(graphics2D);
		//Pintamos la nave nodriza
		motherShip.paint(graphics2D);
		//Pintamos la lista de enemigos
		Iterator<Enemy> it = enemies.iterator();
		while (it.hasNext()) {
			Enemy enemy = it.next();
			enemy.paint(graphics2D);	
		}
		//HUD
		dibujarMarcador();
		//
		//Tenemos que trabajar con el objeto graphics2D que nos da el metodo paint del canvas 
		//Para llamar a este metodo tenemos que poner repaint()
		repaint();
	}
	public void dibujarMarcador() {
		graphics2D.setColor(Color.GRAY);
		graphics2D.fillRect(0,500,800,600);
		graphics2D.setColor(Color.BLACK);
		graphics2D.drawString("Lives: ", 20, 520);
		graphics2D.drawString(String.valueOf(player.getLives()), 650, 660);
		graphics2D.drawString("Score: ", 20, 540);
		graphics2D.drawString(String.valueOf(player.getScore()), 550, 660);
	}
	
	@Override
	public void paint(Graphics g) {
		//super.paint(g);
		g.drawImage(bufferedImageGame,0,0,this); 
		
	}

	/**
	 * Se redefine el m�todo update para evitar pantallazos.
	 */
	@Override
	public void update(Graphics g) {
		paint(g);
	}


	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {
		switch (e.getKeyCode()) {
		case KeyEvent.VK_UP : 
			System.out.println("La lista tiene "+enemies.size());
			
			break;
			
		case KeyEvent.VK_LEFT : 
			System.out.println("la nave se mover� a la izquierda");
			this.player.left();
			//render();
			break;
			
		case KeyEvent.VK_RIGHT : 
			System.out.println("la nave se mover� a la derecha");
			this.player.right();
			//render();
			break;
			
		case KeyEvent.VK_DOWN :
			break;
		}	
		
	}

	@Override
	public void keyReleased(KeyEvent e) {}



	
	
	
	
	
	
	
	
	
	
	/*public BufferedImage conserguirBufferedImage() {
		BufferedImage miImagen=null; //imagen le�da del disco 
		 //leer imagen del disco como BufferedImage 
		try { 
			 //Obtener la direcci�n URL donde est� la imagen 
			URL url = getClass().getResource("imagen.jpg"); 
			if (url==null) 
				System.out.println("no hay url"); 
			miImagen = ImageIO.read(url); 
		}catch (IOException e) { 
				System.out.println("fallo al cargar"); 
		} 
		return miImagen;
	}*/
	
}
