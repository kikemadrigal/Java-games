package Main;
import java.util.Random;

import entities.Enemy;
import Main.Main;

public class EnemyHandler extends Thread{
    private Game game;
    public EnemyHandler(Game game){
        this.game=game;
        System.out.println("El enemy handler ha comenzado");
    }
    public void run() {
    	int aleatorioX=0;
    	int aleatorioY=0;
    	System.out.println(" "+aleatorioX+", "+aleatorioY);
        for(int i=0;i<10;i++){
        	aleatorioX=new Random().nextInt(800);
        	aleatorioY=new Random().nextInt(500);
            Enemy enemy = new Enemy(aleatorioX,aleatorioY, 4);
            enemy.start();
            game.getListEnemies().add(enemy);  
        }

    }			
}
