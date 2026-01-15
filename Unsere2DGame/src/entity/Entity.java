package entity;

import java.awt.image.BufferedImage;

public class Entity {
	
	public int spriteCounter = 0;
	public int spriteNum = 1;
	boolean moving = false;
	public int x, y;
	public int speed;
	
	public BufferedImage Walk1,Walk2,Walk3,Walk4,Walk5,Walk6,Stop1,Stop2,Stop3,Stop4;
	public String direction;
}
