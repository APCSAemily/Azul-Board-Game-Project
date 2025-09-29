/*import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class Leaderboard {
  private ArrayList<Player> leaderboard;
  private int
    
  public int getWinner() {
      return leaderboard.get(0);
  }
  
  public void paint(Graphics g) {
    	Button b = new Button("Next", 24, Color.RED, new Color(0, 183, 255), Color.WHITE);
   	b.setCenterDimensions(Azul.WIDTH / 2, 50, 200, 60);
	b.display(g);
  }*/
 
  //WIP

//added background image 11/22/2022
import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class LeaderboardPanel extends JPanel{
	
	public static BufferedImage leaderboardImg;
	public static int WIDTH = 1600;
	public static int HEIGHT = 960;
	
	Player [] leaderboard = new Player[4];
	private int winner = 0;
	
	
	public LeaderboardPanel() {
		try { leaderboardImg = ImageIO.read(Factory.class.getResource("/Images/Leaderboard2.jpg")); }
		catch (IOException e) { System.out.println("Error"); }
		for (int i = 0; i < 4; i++) leaderboard[i] = AzulPanel.players[i];
		repaint();	
	}
	
	public void paint(Graphics g) {
		g.drawImage(leaderboardImg, 0, 0, WIDTH, HEIGHT, null);
		displayLeaderboard(g);
	}
	
	public void displayLeaderboard(Graphics g) {
		Arrays.sort(leaderboard, (x, y) -> y.getPoints() - x.getPoints());
		g.setColor(Color.black);
		g.setFont(new Font("Times New Roman", Font.BOLD, 36));
		g.drawString(leaderboard[0].toString(), 1000, 160);
		g.drawString(leaderboard[1].toString(), 1000, 340);
		g.drawString(leaderboard[2].toString(), 1000, 520);
		g.drawString(leaderboard[3].toString(), 1000, 700);
		
	}
	
	
		
}
