import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;
import javax.swing.border.*;

public class Tile {
	/* The default WIDTH and HEIGHT of a Tile */
	public static final int WIDTH = 45, HEIGHT = 45;
	public static final int BORDER_WIDTH = 5;

	/* 0: Black_Tile
	 * 1: Blue_Tile
	 * 2: Light_Blue_Tile
	 * 3: Red_Tile
	 * 4: Yellow_Tile
	 */

	/* Images of each tile */
	private static String [] images = "Black_Tile Blue_Tile Light_Blue_Tile Red_Tile Yellow_Tile Number_1_Tile".split(" ");

	/* Index of the tile (0-3) */
	private int tileIndex;

	/* The actual width and height of a Tile (size factor included) */
	private int width = WIDTH, height = HEIGHT;

	/* The x and y coordinates of the top-left corner of the tile */
	private int x, y;


	/* How big to display the tile vs its actual width and height (i.e 0.5, 1, etc. ) */
	private double sizeFactor = 1;

	/* Boolean denoting whether or not the tile is highlighted */
	public boolean highlighted;
	
	/* Which factory the tile belongs to */
	private Factory factory;
	
	public boolean scored = false;

	
	public Tile(int tileIndex) {
		this.tileIndex = tileIndex;
	}

	public Tile(int tileIndex, int x, int y) {
		this.tileIndex = tileIndex;
		this.x = x;
		this.y = y;
	}

	/* Returns the image of the tile */
	public BufferedImage getImage() {
		try {
			return ImageIO.read(Tile.class.getResource("/Images/" + images[tileIndex] + ".png"));
		} catch (Exception e) { System.out.println("Error"); }
		return null;
	}

	public String getName() { return images[tileIndex]; }
	public int getWidth() { return width; }
	public int getHeight() { return height; }
	public int getX() { return x; }
	public int getY() { return y; }
	public int getTileIndex() { return tileIndex; }
	public Factory getFactory() { return factory; }

	public void setX(int x) { this.x = x; }
	public void setY(int y) { this.y = y; }
	public void setCoords(int x, int y) { setX(x); setY(y); }
	public void setFactory(Factory f) { factory = f; }

	public boolean equals(Object o) {
		if (o.getClass() != this.getClass()) return false;
		return tileIndex == ((Tile) o).tileIndex && (factory == ((Tile) o).getFactory());
	}


	public void setFactor(double factor) {
		sizeFactor = factor;
		width = (int) (WIDTH * factor);
		height = (int) (HEIGHT * factor);
	}

	public void setHighlighted(boolean highlighted) {
		this.highlighted = highlighted;
	}

	/* Returns if a Tile contains the coordinate (x2, y2) */
	public boolean isClicked(int x2, int y2) {
		return x2 >= x && x2 <= x + width && y2 >= y && y2 <= y + height;
	}

	/*  Displays the tiles on Game Board */
	public void display(Graphics g) {
		if (highlighted) {
			int border = (int) (BORDER_WIDTH * sizeFactor);
			g.setColor(Color.YELLOW);
			g.fillRect(x - border, y - border, width + 2 * border, height + 2 * border);
		} g.drawImage(getImage(), x, y, width, height, null);
	}

	public String toString() {
		return tileIndex + " " + highlighted;
	}
}
