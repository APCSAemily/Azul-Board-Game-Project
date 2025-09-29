import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class Factory {
	/* Image of the factory */
	private static BufferedImage image;

	/* An ArrayList containing each tile */
	private ArrayList<Tile> tiles = new ArrayList<Tile> ();

	/* x and y coordinates of the center, respectively */
	public int x, y;

	/* Radius of the factory */
	public int r;
	
	public String type = "Factory";

	/* Constructor: sets the correct dimensions */

	public Factory() {

	}
	public Factory(int x, int y, int r) {
		this.x = x; this.y = y; this.r = r;
		try { image = ImageIO.read(Factory.class.getResource("/Images/Azul Factory.png")); }
		catch (IOException e) { System.out.println("Error"); }

		for (int i = 0; i < 4; i++) {
			addTile(AzulPanel.bag.tileBag.remove(0));
			tiles.get(tiles.size() - 1).setFactor(.55);
		}
	}

	/* Determines if the coordinate of the click, (x1, y1) is inside the factory */
	public boolean isClicked(int x1, int y1) {
		int dX = x - x1, dY = y - y1;
		return dX * dX + dY * dY <= r * r;
	}

	/* Draws the factory on the JPanel with the center at (x, y) and a radius length of r including the tiles */
	public void display(Graphics g) {
		// Draw the factory
		g.drawImage(image, x - r, y - r, 2 * r, 2 * r, null);
		// Draw the tile(s)
		final int WIDTH = (int) (45 * .55), HEIGHT = (int) (45 * .55);
		int [] xPos = new int[] {x - 5 - WIDTH, x + 5, x - 5 - WIDTH, x + 5};
		int [] yPos = new int[] {y - 5 - HEIGHT, y - 5 - HEIGHT, y + 5, y + 5};
		for (int i = 0; i < tiles.size(); i++) {
			tiles.get(i).setCoords(xPos[i], yPos[i]);
			tiles.get(i).display(g);
		}
	}

	/* Add Tile t to the tiles ArrayList */
	public void addTile(Tile t) {
		t.setFactory(this);
		tiles.add(t);
	}
	
	//Remove a tile from tiles list and return it
	public Tile removeTile(int index) {
		return tiles.remove(index);
	}

	/* Highlight all selected tiles */
	public void select(Tile t) {
		for (int i = 0; i < tiles.size(); i++) {
			tiles.get(i).setHighlighted(tiles.get(i).equals(t));
			// if (tiles.get(i).equals(t)) System.out.print(i + " " + tiles.get(i));
		}
	}

	public void removeUnselected () {
		Center center = AzulPanel.center;
		for (Tile t: tiles) {
			if (!t.highlighted) center.addTile(t);
		} tiles.clear();
	}

	public ArrayList<Tile> getTiles() { return tiles; }

	/* Displays the contents of tiles and the dimensions of the factory */
	public String toString() {
		return "";
	}
	
	public void centerChosen(Player p) {}
}
