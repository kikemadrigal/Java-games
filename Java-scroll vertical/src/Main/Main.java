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
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

import javax.swing.JFrame;
import javax.swing.JPanel;

import entities.Background;
import entities.Enemy;
import Main.EnemyHandler;
import entities.MotherShip;
import entities.Player;
import utils.MiBufferedImage;
import java.util.*;

public class Main{
	public Main() {}
	public static void main(String[] args) {
		Game game=new Game();	
		EnemyHandler enemyHandler=new EnemyHandler(game);
		enemyHandler.start();

		System.out.println(" "+game.getListEnemies().size());
		//bucle principal
		while(true) {
			try {
				Thread.sleep(50);
			} catch (InterruptedException e) {}
			game.render();
		}
	}
	
	


}
