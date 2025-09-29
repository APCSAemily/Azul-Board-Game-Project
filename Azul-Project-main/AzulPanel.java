import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class AzulPanel extends JPanel implements MouseMotionListener, MouseListener {
	public static final int MARGIN = 100;
	public static final int NUM_FACTORIES = 3, NUM_PLAYERS = 4;
	public static ArrayList<Factory> factories;

	public static Player [] players;
	private int currentPlayerIndex;
	private ArrowButton [] buttons;
	private ArrowButton floorButton;
	private Button endTurnButton;
	private static BufferedImage img1, img2, img3, img4;
	private boolean hasSelectedTiles, turnOver, clickedArrow, continueClicked;

	public static Center center = new Center(950, 480, 150);
	public static Color background;
	public static Bag bag = new Bag();
	
	public int counter = 0;

	public AzulPanel () {
		addMouseListener(this);
		addMouseMotionListener(this);

		factories = new ArrayList<Factory> ();
		players = new Player[4];
		for (int i = 0; i < 4; i++) players[i] = new Player();
		currentPlayerIndex = 0;
		hasSelectedTiles = false;
		clickedArrow=false;
		background = getBackground();

		try {
			img1 = ImageIO.read(this.getClass().getResource("/Images/Arrow Button.png"));
			img2 = ImageIO.read(this.getClass().getResource("/Images/Arrow Button (2).png"));
			img3 = ImageIO.read(this.getClass().getResource("/Images/Arrow Button (1).png"));
		} catch (Exception e) { System.out.println("Error"); }
		buttons = new ArrowButton[5];
		for (int i = 0; i < 5; i++) {
			buttons[i] = new ArrowButton(img1, img2, img3);
			buttons[i].setWidth(50); buttons[i].setHeight(25);
			buttons[i].setCoords(50, 410 + 45 * i);
			buttons[i].setEnabled(false);
		} floorButton = new ArrowButton(img1, img2, img3);
		floorButton.setWidth(50); floorButton.setHeight(25);
		floorButton.setCoords(50, 410 + 45 * 4 + 75);
		floorButton.setEnabled(false);
		
		try {
			img1 = ImageIO.read(this.getClass().getResource("/Images/button.png"));
			img2 = ImageIO.read(this.getClass().getResource("/Images/button (2).png"));
			img3 = ImageIO.read(this.getClass().getResource("/Images/button (1).png"));
			img4 = ImageIO.read(this.getClass().getResource("/Images/woodtable.jpg"));
		} catch (Exception e) { System.out.println("Error"); }
		endTurnButton = new Button(img1, img2, img3);
		endTurnButton.setWidth(140); endTurnButton.setHeight(50);
		endTurnButton.setCenterCoords(800, 800);
		endTurnButton.setEnabled(false);

		int radius = 200, factoryRadius = 50;
		initFactory(MARGIN + 500 + MARGIN + radius + factoryRadius, 230 + radius + factoryRadius, radius);
		// center.addTile(new Tile(5));

		repaint();
	}
	public void paint(Graphics g) {
		// System.out.println(currentPlayerIndex);
		// Main game board
		g.drawImage(img4, 0, 0, 1600, 960 , null );
		players[currentPlayerIndex].getBoard().position = 0;
		paintBoard(g, players[currentPlayerIndex].getBoard(), 100, 230, 1);
		g.setColor(Color.cyan);
		g.fillRoundRect(280, 203, 150, 25, 15, 15);
		g.setColor(Color.black);
		g.setFont(new Font("Times New Roman", Font.BOLD, 13));
		g.drawString(getPlayerDescription(currentPlayerIndex), 300, 220);

		// Other players' game boards
		int i0 = currentPlayerIndex;
		int i1 = (i0 + 1) % 4;
		int i2 = (i1 + 1) % 4;
		int i3 = (i2 + 1) % 4;
		players[i1].getBoard().position = 1;
		players[i2].getBoard().position = 2;
		players[i3].getBoard().position = 3;
		paintBoard(g, players[i1].getBoard(), 1300, 100, 0.4);
		paintBoard(g, players[i2].getBoard(), 1300, 380, 0.4);
		paintBoard(g, players[i3].getBoard(), 1300, 660, 0.4);

		g.setColor(Color.cyan);
		g.fillRoundRect(1300, 73, 145, 25, 15, 15);
		g.fillRoundRect(1300, 353, 145, 25, 15, 15);
		g.fillRoundRect(1300, 633, 145, 25, 15, 15);

		g.setColor(Color.black);
		g.setFont(new Font("Times New Roman", Font.BOLD, 13));
		g.drawString(getPlayerDescription(i1), 1315, 90);
		g.drawString(getPlayerDescription(i2), 1315, 370);
		g.drawString(getPlayerDescription(i3), 1315, 650);

		
		g.setColor(new Color(100, 143, 237));
		g.fillRoundRect(100, 50, 1000, 110, 50, 50);
		g.setColor(Color.BLACK);
		g.setFont(new Font("Times New Roman", Font.BOLD, 28));
		g.drawString("Select tiles(s) from the center or factories", 110, 115);
		
		if (hasSelectedTiles) {
			g.setColor(new Color(100, 143, 237));
			g.fillRoundRect(100, 50, 1000, 110, 50, 50);
			g.setColor(Color.BLACK);
			g.setFont(new Font("Times New Roman", Font.BOLD, 28));
			g.drawString("Click the arrow corresponding to the pattern line you", 110, 103);
			g.drawString("want to place the tile(s)", 110, 134);
		}

		if (clickedArrow) {
			g.setColor(new Color(100, 143, 237));
			g.fillRoundRect(100, 50, 1000, 110, 50, 50);
			g.setColor(Color.BLACK);
			g.setFont(new Font("Times New Roman", Font.BOLD, 28));
			g.drawString("Tiles have been placed. Click continue to go to the next person", 110, 115);
			// wip
		}
		if (isRoundOver()) {
			g.setColor(new Color(100, 143, 237));
			g.fillRoundRect(100, 50, 1000, 110, 50, 50);
			g.setColor(Color.BLACK);
			g.setFont(new Font("Times New Roman", Font.BOLD, 28));
			g.drawString("Tiles have been placed. Click continue to see scoring", 110, 115);
			if(continueClicked) {
				g.setColor(new Color(100, 143, 237));
				g.fillRoundRect(100, 50, 1000, 110, 50, 50);
				g.setColor(Color.BLACK);
				g.setFont(new Font("Times New Roman", Font.BOLD, 28));
				g.drawString("Scores have been updated and the round has finished", 110, 105);
				g.drawString("click continue to see your gameboard", 110, 130);
			}
		}
		
		if(hasGameEndedYet()) {
			for (int i = 0; i < NUM_PLAYERS; i++) {
				players[i].getBoard().addBonus();
				players[i].addPoints(players[i].bonus);
			}
			try {
			LeaderboardFrame f = new LeaderboardFrame("Final Standings");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				System.out.println("Error");
			}
			
		}
		

		// Factories
		paintFactory(g);

		// Center
		center.display(g);

		// Buttons
		paintButtons(g);
		floorButton.display(g);

		// End Turn Button
		paintContinueButton(g);
	}
	
	public void animate(Graphics g, Tile t, int toX) {
		t.setX(t.getX() + Math.min(10, toX - t.getX()));
		t.display(g);
		repaint();
	}
	
	public String getPlayerDescription(int player) {
		return "Player " + (player + 1) + ": " + players[player].getPoints();
	}

	public void paintBoard(Graphics g, Gameboard gb, int x, int y, double factorSize) {
		gb.setFactor(factorSize);
		gb.coords = new Point(x, y);
		gb.display(g, x, y);
	}

	public void initFactory(int centerX, int centerY, int radius) {
		double angle = 0;
		for (int i = 0; i < NUM_FACTORIES; i++) {
			int x = (int) (Math.sin(Math.toRadians(angle)) * radius);
			int y = (int) (Math.cos(Math.toRadians(angle)) * radius);
			Factory f = new Factory(x + centerX, y + centerY, 50);
			factories.add(f);
			angle += 360 / NUM_FACTORIES;
		}
	}
	public void paintFactory(Graphics g) {
		for (int i = 0; i < NUM_FACTORIES; i++) {
			factories.get(i).display(g);
		}
	}

	public void initButtons() {
		for (int i = 0; i < buttons.length; i++) {
			buttons[i].setEnabled(true);
		} hasSelectedTiles = true;
	}
	public void clickArrowButtons(int x, int y) {
		for (int i = 0; i < buttons.length; i++) {
			if (buttons[i].isClicked(x, y)) {
				buttons[i].setEnabled(false);
				buttons[i].setHovering(false);
				endTurnButton.setEnabled(true);
				endTurnButton.setHovering(false);
				paintButtons(getGraphics());
				clickedArrow=true;
				hasSelectedTiles = false;
				continueClicked = false;

				int tileIndex = -1, count = 0;
				factories.add(center);
				for (Factory f: factories) {
					for (Tile t: f.getTiles()) {
						if (t.highlighted) { tileIndex = t.getTileIndex(); count ++; }
					}
					if (tileIndex != -1) {
						if (f.equals(center) && center.firstTile != null) { 
							players[currentPlayerIndex].getBoard().floorLine.add(new Tile(5));
							center.firstTile = null;
							// System.out.println(players[currentPlayerIndex].getBoard().floorLine);
						}
						players[currentPlayerIndex].getBoard().fillPatternLine(i, tileIndex, count);
						repaint();
						f.removeUnselected();
						repaint();
						break;
					}
				} factories.remove(center);
			}
		}
		
		if (floorButton.isClicked(x, y)) {
			floorButton.setEnabled(false);
			floorButton.setHovering(false);
			endTurnButton.setEnabled(true);
			endTurnButton.setHovering(false);
			paintButtons(getGraphics());
			clickedArrow=true;
			hasSelectedTiles = false;
			continueClicked = false;
			
			int tileIndex = -1, count = 0;
			factories.add(center);
			for (Factory f: factories) {
				for (Tile t: f.getTiles()) {
					if (t.highlighted) { tileIndex = t.getTileIndex(); count ++; }
				}
				if (tileIndex != -1) {
					if (f.equals(center) && center.firstTile != null) { 
						players[currentPlayerIndex].getBoard().floorLine.add(new Tile(5));
						center.firstTile = null;
						// System.out.println(players[currentPlayerIndex].getBoard().floorLine);
					}
					for (int i = 0; i < count; i++)
						players[currentPlayerIndex].getBoard().floorLine.add(new Tile(tileIndex));
					repaint();
					f.removeUnselected();
					repaint();
					break;
				}
			} factories.remove(center);
		}
		
		
	}
	public void paintButtons(Graphics g) {
		for (int i = 0; i < buttons.length; i++) buttons[i].display(g);
	}

	public Tile getTileClicked(int x, int y) {
		factories.add(center);
		for (Factory f: factories) {
			for (Tile t : f.getTiles()) {
				if (t.isClicked(x, y)) return t;
			}
		} factories.remove(center);
		return null;
	}
	public void resetTiles() {
		factories.add(center);
		for (Factory f: factories) {
			for (Tile t: f.getTiles()) t.setHighlighted(false);
		} factories.remove(center);
	}
	public void selectTiles(Tile t) {
		// resetTiles();
		factories.add(center);
		for (Factory f: factories) {
			if (f.getTiles().contains(t)) { 
				f.select(t);
				if (center.firstTile != null) {
					if (f.equals(center)) {
						center.firstTile.setHighlighted(true);
					} else {
						center.firstTile.setHighlighted(false);
					}
				}
			}
		} factories.remove(center);

		Gameboard board = players[currentPlayerIndex].getBoard();
		final int SIZE = Gameboard.SIZE;
		for (int row = 0; row < SIZE; row++) {
			Tile last = board.patternLine[row][SIZE - 1];
			if ((last != null && last.getTileIndex() != t.getTileIndex()) || 
	                board.patternLine[row][SIZE - row - 1] != null ||
	                board.wall[row][board.getWallIndex(row, t)] != null){
	                buttons[row].setEnabled(false);
	            }
		} floorButton.setEnabled(true);
	}

	public void paintContinueButton(Graphics g) {
		endTurnButton.display(g);
	}
	public void clickButton(int x, int y) {
		
        if (endTurnButton.isClicked(x, y)) {
            endTurnButton.setEnabled(false);
            endTurnButton.setHovering(false);
            turnOver = true;
            clickedArrow = false;
            continueClicked = true;

            paintContinueButton(getGraphics());
        }
        repaint();
    }
	
	public boolean isRoundOver() {
		for (Factory f: factories) if (!f.getTiles().isEmpty()) return false;
		if (!center.getTiles().isEmpty()) return false;
		return true;
	}

	public void reset() {
		System.out.println("is round over " + isRoundOver());
		if (isRoundOver()) {
			//System.out.println("L");
			if (counter == 0) {
				for (int i = 0; i < NUM_PLAYERS; i++) 
					players[i].getBoard().updateWall();
			}
			counter++;
			repaint();
			if(counter == NUM_PLAYERS + 1) {
				resetRound();
			}
		}
		turnOver = false;
		currentPlayerIndex ++; currentPlayerIndex %= 4;
		// for (ArrowButton b: buttons) b.setEnabled(true);
		if (!isRoundOver()) { endTurnButton.setEnabled(false); endTurnButton.setHovering(false); }
		else { endTurnButton.setEnabled(true); }
		resetTiles();
		repaint();
	}
	
	public void resetRound() {
		counter = 0;
		System.out.println("RESETTING ROUND");
		for(int i = 0; i < players.length; i++) {
			if(players[i].hasFirstTile) {
				currentPlayerIndex = i;
				players[i].hasFirstTile = false;
			}
			players[i].getBoard().floorLine.clear();
		}
		bag.fillTileBag();
		center.firstTile = new Tile(5);
		
		for(int i = 0; i < NUM_FACTORIES; i++) {
			for(int j = 0; j<4; j++) {
				Tile t = bag.removeTile();
				t.setFactor(.55);
				factories.get(i).addTile(t);
			}
		}
		repaint();
	}

	 public boolean hasGameEndedYet() {
         for(int i = 0; i < NUM_PLAYERS; i++) {
            for (int j = 0; j < 5; j++) {
               if(players[i].getBoard().isRowFilled(j)) {
                   return true;
               }
            }
         } return false;
    }
	 
	public void mouseClicked(MouseEvent e) {

	}
	public void mousePressed(MouseEvent e) {
		int x = e.getX(), y = e.getY();
		Tile t = getTileClicked(x, y);

		if (t != null && !hasSelectedTiles) initButtons();
		repaint();
		clickArrowButtons(x, y);
		clickButton(x, y);
		if (t != null && !endTurnButton.isEnabled()) for (ArrowButton b: buttons) b.setEnabled(true);
		if (t == null) return;

		resetTiles();
		selectTiles(t);

		repaint();
	}
	public void mouseReleased(MouseEvent e) {
		int x = e.getX(), y = e.getY();
		
		System.out.println("Turnover: " + turnOver);
		if (turnOver) {
			reset();
		}

		if (endTurnButton.isEnabled()) {
			for (ArrowButton b: buttons) {
				b.setEnabled(false);
				b.setHovering(false);
			} floorButton.setEnabled(false); floorButton.setHovering(false);
		}

		if (hasSelectedTiles) return;
		for (int i = 0; i < buttons.length; i++) {
			if (buttons[i].inBounds(x, y)) {
				buttons[i].setHovering(true);
			} else buttons[i].setHovering(false);
			paintButtons(getGraphics());
		} paintContinueButton(getGraphics());
		
		floorButton.setHovering(floorButton.inBounds(x, y));
		floorButton.display(getGraphics());
	}
	public void mouseEntered(MouseEvent e) { }
	public void mouseExited(MouseEvent e) { }

	public void mouseDragged(MouseEvent e) { }
	public void mouseMoved(MouseEvent e) {
		int x = e.getX(), y = e.getY();
		if (!hasSelectedTiles) return;
		for (int i = 0; i < buttons.length; i++) {
			if (buttons[i].inBounds(x, y)) {
				buttons[i].setHovering(true);
			} else buttons[i].setHovering(false);
			paintButtons(getGraphics());
		}
		
		if (floorButton.inBounds(x, y)) { floorButton.setHovering(true); }
		else floorButton.setHovering(false);
		floorButton.display(getGraphics());
		endTurnButton.setHovering(endTurnButton.inBounds(x, y));
		paintContinueButton(getGraphics()); repaint();
		repaint();
	}
}
