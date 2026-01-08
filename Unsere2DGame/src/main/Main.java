package main;

import javax.swing.*;

public class Main {
	
	public static void main(String[]  args) {
	
	JFrame frame = new JFrame();
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// kann der Benutzer die "x" fur exit der Spiel
	frame.setResizable(false);
	frame.setTitle("2D Adventure");
	
	GamePanel gamePanel = new GamePanel();
	frame.add(gamePanel);
	
	frame.pack();
	
	frame.setLocationRelativeTo(null); // Die fenster wurde in die mitte plaziert weil die standort ist nicht definiert
	frame.setVisible(true);
	
	
	gamePanel.startGameThread();
	
	}
	
	

}