import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class Gameboard {
	/* The width and height of the board */
	public static int WIDTH = 500, HEIGHT = 500;
	
	/* added by Emily 11/17/2022. Used for getting the coordinates from the wall. */
	/*public static int marginWall = 45; //margin in pixels
	public static int referencewallX = 365; // reference coordinate. Top left corner of the wall.
	public static int referencewallY = 404; // reference coordinate.*/
	
	/* added by Emily 11/30/2022. Updated it so that the referenceWall is switched to the factory corner. */
	public static int marginWall = 43; //margin in pixels
	public static int referencewallX = 100; // reference coordinate. Top left corner of the wall.
	public static int referencewallY = 230; // reference coordinate.
	
	/* added by Emily 11/30/2022. Minimized References.*/
	public static int referencewallXMini = 1300;
	public static int referencewallYMini = 100;
	public static int marginWallMini = 18;
	
	/* The font size */
	public static int FONT_SIZE = 24;
	
	/* The width and height of the wall (in squares) */
	public static int SIZE = 5;
	
	/* Coordinates of the top left corner of the board */
	public static Point coords; 
	
	
	public static BufferedImage image;

	/* How big to display the game board vs its actual width and height (i.e 0.5, 1, etc. ) */
	public double sizeFactor = 1;
	
	/* The relative location of the board 
	 * 0 -> Larger board
	 * 1 -> Top
	 * 2 -> Middle
	 * 3 -> Bottom
	 */
	public int position;
	
	/* The wall and pattern line of the game board */
	public Tile [][] wall, patternLine;
	
	/* The floor line of the game board */
	public ArrayList<Tile> floorLine;
	
	public Player player;
	
	public Gameboard(Player p) {
		try { image = ImageIO.read(Factory.class.getResource("/Images/Azul Board.jpg")); }
		catch (IOException e) { System.out.println("Error"); }
		
		wall = new Tile[SIZE][SIZE];
		patternLine = new Tile[SIZE][SIZE];
		floorLine = new ArrayList<Tile> ();
		player = p;
	}
	
	/* Tallies up points depending on rows/columns, moves gameboard piece accordingly, returns points */
	public int countPoints() { 
		return 0;
	}
	
	/* Returns whether or not the game should end (5 consecutive) */
	public boolean isEndGame() {
		return false;
	}
	
	/* Displays the gameBoard */
	public void display(Graphics g, int x, int y) {
		int width = (int) (WIDTH * sizeFactor);
		int height = (int) (HEIGHT * sizeFactor);
		g.drawImage(image, x, y, width, height, null);
		
		displayPatternLine(g);
		displayWall(g);
		displayFloorLine(g);
	}
	
	public void displayPatternLine(Graphics g) {
		marginWall = 45;
		int width = (int) (WIDTH * sizeFactor);
		for (int i = 0; i < SIZE; i++) {
			for (int j = SIZE - 1; j >= SIZE - i - 1; j--) {
				if (patternLine[i][j] != null) {
					Tile t = patternLine[i][j]; t.setFactor(sizeFactor);
					// System.out.println(getXcoordinateWall(j) - width / 2 + " " +  getYcoordinateWall(i));
					t.setCoords(getXcoordinateWall(j) - width / 2, getYcoordinateWall(i));
					t.display(g);
				}
			}
		} marginWall = 43;
	}
	public void displayWall(Graphics g) {
		for (int i = 0; i < SIZE; i++) {
			for (int j = 0; j < SIZE; j++) {
				Tile t = wall[i][j];
				if (t != null) {
					t.setCoords(getXcoordinateWall(j) - 5, getYcoordinateWall(i));
					t.setFactor(sizeFactor);
					t.display(g);
				}
			}
		}
	}
	public void displayFloorLine(Graphics g) {
		System.out.println(player + " " + floorLine);
		int x = coords.x + (int) (20 * sizeFactor), y = coords.y + (int) (425 * sizeFactor);
		for (int i = 0; i < Math.min(7, floorLine.size()); i++) {
			Tile t = floorLine.get(i); 
			t.setFactor(sizeFactor);
			t.setCoords(x, y);
			t.display(g);
			x += (int) (47 * sizeFactor);
		}
	}
	
	public void setFactor(double factor) {
		sizeFactor = factor;
	}
	
	public void fillPatternLine(int row, int tileIndex, int numTiles) {
		int i = SIZE - 1;
		while (i >= SIZE - row - 1 && patternLine[row][i] != null) i --;
		System.out.println(i);
		
		int tilesLeft = numTiles;
		for (int j = 0; j < numTiles; j++) {
			if (i - j >= SIZE - row - 1) { patternLine[row][i - j] = new Tile(tileIndex); tilesLeft --; }
		} while (tilesLeft --> 0 && floorLine.size() < 7) floorLine.add(new Tile(tileIndex));
	}
	
	/* Check to see if a row on pattern line is filled */
	public boolean isPatternLineFilled(int row){
		for(int col = SIZE - row - 1; col < patternLine[0].length; col++) {
			if(patternLine[row][col] == null)
				return false;
		}
		return true;
	}
	
	public void updateWall() {
		for (int row = 0; row < 5; row++) {
			if (isPatternLineFilled(row)) {
				int col = getWallIndex(row, patternLine[row][SIZE - 1]);
				wall[row][col] = patternLine[row][SIZE - 1];
				player.addPoints(getScore(row, col));
				Arrays.fill(patternLine[row], null);
			}
		} 
		System.out.println(player.getPoints());
		player.addPoints(-getScoreDeducted());
		System.out.println(getScoreDeducted());
		System.out.println("Points: " + player.getPoints());
	}
	
	public boolean isRowFilled(int row) {
		for (int i = 0; i < SIZE; i++)
			if (wall[row][i] == null) return false;
		return true;
	}
	public boolean isColFilled(int col) {
		for (int i = 0; i < SIZE; i++)
			if (wall[i][col] == null) return false;
		return true;
	}
	
	public void addBonus() {
		for (int r = 0; r < SIZE; r++)
			if (isRowFilled(r)) player.bonus += 2;
		for (int c = 0; c < SIZE; c++)
			if (isColFilled(c)) player.bonus += 7;
		
		for (int i = 0; i < 5; i++) {
			boolean containsAll = true;
			for (int r = 0; r < SIZE; r++) {
				if (wall[r][getWallIndex(r, new Tile(i))] == null) containsAll = false;
			} if (containsAll) player.bonus += 10;
		}
	}
	
	public int getScore(int row, int col) {
		int leftRow = row, rightRow = row;
		int topCol = col, bottomCol = col;
		while (leftRow >= 0 && wall[leftRow][col] != null) leftRow --;
		while (rightRow < SIZE && wall[rightRow][col] != null) rightRow ++;
		while (topCol >= 0 && wall[row][topCol] != null) topCol --;
		while (bottomCol < SIZE && wall[row][bottomCol] != null) bottomCol ++;
		leftRow ++; rightRow --; topCol ++; bottomCol --;
		int score = 0; 
		if (leftRow != rightRow) score += rightRow - leftRow + 1;
		if (topCol != bottomCol) score += bottomCol - topCol + 1;
		score = Math.max(1, score);
        	return score;
	}
	public int getScoreDeducted() {
		int score = 0;
		for(int i = 0; i < floorLine.size(); i++) {
            if(i <= 1) score ++;
            else if(i <= 4) score += 2;
            else if(i <= 6) score += 3;
        } return score;
	}
	
	/* Get wall index of each tile depending on color and row */
	public int getWallIndex(int row, Tile t) {
		int index;
		
		if(t.getTileIndex()==0)
			index = 3;
		else if (t.getTileIndex()==1)
			index = 0;
		else if (t.getTileIndex()==2)
			index = 4;
		else if (t.getTileIndex()==3)
			index = 2;
		else
			index = 1;
		
		index += row;
		if(index > 4)
			index -= 5;
		
		return index;
	}
	
	/* Gets the X coordinate from the wall. Added by Emily */
	public int getXcoordinateWall(int col) {
		if (position == 0) return referencewallX + 265 + (col * marginWall);
		return referencewallXMini + 105 + (col * marginWallMini);
	}
	/* Gets the Y coordinate from the wall. Added by Emily */
	public int getYcoordinateWall(int row) {
		if (position == 0) return referencewallY + 176 + (row * marginWall);
		else if(position == 1) {
			return referencewallYMini + 68 + (row * marginWallMini);
		}else if(position == 2) {
			return referencewallYMini + 68 + 280 + (row * marginWallMini);
		}else {
			return referencewallYMini + 68 + 560 +(row * marginWallMini);
		}
	}
	
	/* Gets the String of both the X and Y together. Added by Emily */
	public String getCoordinateStringWall(int row, int col) {
		int currentXWall = referencewallX + 265 + (col * marginWall);
		int currentYWall = referencewallY + 176 + (row * marginWall);
		return "( " + currentXWall + " , " + currentYWall + " )";
	}
}
