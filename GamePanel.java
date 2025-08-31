package My2DGame;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;
import javax.swing.plaf.DimensionUIResource;

import My2DGame.main.KeyHandler;

public class GamePanel extends JPanel implements Runnable{
    //set screen settings
    final int origTileSize = 16; //16x16 tileset
    final int scale = 3;
    final int tileSize = origTileSize * scale;
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;
    final int screenWidth = tileSize * maxScreenCol; //768 px
    final int screenHeight = tileSize * maxScreenRow; //576 px

    //FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();

    Thread gameThread;

    //set player default position
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4;

    public GamePanel(){
        this.setPreferredSize(new DimensionUIResource(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
       //create game loop
       double drawInterval = 1000000000/FPS;
       double nextDrawTime = System.nanoTime() + drawInterval;

       while (gameThread != null){
        // to test - System.out.println("Game loop running...");
        long currentTime = System.nanoTime();
        System.out.println("Current in-game time:" + currentTime);

        //add character position
        update();

        //draw the screen with updated info
        repaint();

        try {
            double remainingTime = nextDrawTime - System.nanoTime();
            remainingTime = remainingTime/1000000;
            
            if (remainingTime < 0) {
                remainingTime = 0;
            }

            Thread.sleep((long)remainingTime);
            nextDrawTime += drawInterval;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
       }
    }

    public void update(){
        
        if (keyH.upPressed == true) {
            playerY -=playerSpeed; //decrement
        }
        else if (keyH.downPressed == true) {
            playerY += playerSpeed;
        }
        else if (keyH.leftPressed == true) {
            playerX -= playerSpeed;
        }
        else if (keyH.rightPressed == true) {
            playerX += playerSpeed;
        }

    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.white);
        g2.fillRect(playerX, playerY, tileSize, tileSize);
        g2.dispose(); //helps save memory
    }

}
