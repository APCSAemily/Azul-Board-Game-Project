import java.awt.event.*;
import javax.swing.JFrame;
import java.awt.*;
import javax.swing.*;
public class Azul extends JFrame {
	public static int WIDTH = 1600, HEIGHT = 960;
	
	
	public Azul(String title) {
		//updated on 12/4/10:45 AM by Emily
		super(title);
		AzulPanel panelOne = new AzulPanel();
		setSize(WIDTH, HEIGHT);
		setBackground(Color.green);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		add(panelOne);
		setVisible(true);
			
		Leaderboard m = new Leaderboard();
		setSize(WIDTH, HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		add(m);
		setVisible(true);
		
	}
	
	
}


