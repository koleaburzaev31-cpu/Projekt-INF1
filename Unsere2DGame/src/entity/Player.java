package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyBinds;

public class Player extends Entity {
	
	int spriteCounter = 0;
	int spriteNum = 1;
	int groundY;
	boolean moving = false;
	boolean mirror = false;
	boolean onGround = false;
	
	double velocityY = 0;
	double gravity = 0.5;
	double jumpStrength = -10;
	GamePanel gp;
	KeyBinds keyH;
	
	public Player(GamePanel gp, KeyBinds keyH) {
		
		this.gp = gp;
		this.keyH = keyH;
		
		setDefaultValues();
		getPlayerImage();
		
		
	}
	public void setDefaultValues() {
		
		x = 100;
		y = 100;
		speed = 4;
		direction = "down";
		groundY = gp.screenHeight - gp.tileSize;

	}
	public void getPlayerImage() {
		
		try {
			
			Stop1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Stop1.png"));
			Stop2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Stop2.png"));
			Stop3 = ImageIO.read(getClass().getResourceAsStream("/res/player/Stop3.png"));
			Stop4 = ImageIO.read(getClass().getResourceAsStream("/res/player/Stop4.png"));
			Walk1 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (1).png"));
			Walk2 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (2).png"));
			Walk3 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (3).png"));
			Walk4 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (4).png"));
			Walk5 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (5).png"));
			Walk6 = ImageIO.read(getClass().getResourceAsStream("/res/player/Run (6).png"));
		
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	public void update() {
					
			if (y > gp.screenHeight - gp.tileSize) {
				y = gp.screenHeight - gp.tileSize;
			}
		if(keyH.leftPressed == true) {
			direction = "left";
			x -= speed;
			mirror = true;
		}
		else if(keyH.rightPressed == true) {
			direction = "right";
			x += speed;
			mirror = false;
		}
		if(keyH.upPressed && onGround) {
			velocityY = jumpStrength;
			onGround = false;
		}
		
		velocityY += gravity;
		y += velocityY;
		
		if	(y >= groundY) {
			y = groundY;
			velocityY = 0;
			onGround = true;
		}
		if (moving && onGround) {
	        spriteCounter++;
	        if (spriteCounter > 10) {
	            spriteNum++;
	            if (spriteNum > 6) spriteNum = 1;
	            spriteCounter = 0;
	        }
	    } else {
	        spriteNum = 1;
	    }
	}
	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		
		switch(direction) {
		case "up":
			image = Stop1;
			break;
		case "down":
			image = Stop2;
			break;
		case "left":
			image = Stop3;
            break;
		case "right":
            if (spriteNum == 1) image = Walk1;
            if (spriteNum == 2) image = Walk2;
            if (spriteNum == 3) image = Walk3;
            if (spriteNum == 4) image = Walk4;
            if (spriteNum == 5) image = Walk5;
            if (spriteNum == 6) image = Walk6;
            break;
		}
		g2.drawImage(image, x ,y ,gp.tileSize, gp.tileSize, null);
	}
}
