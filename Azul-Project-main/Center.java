import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class Center extends Factory {
	public Tile firstTile = new Tile(5);
	
    public Center(int x, int y, int r) {
        super();
        super.x = x; super.y = y; super.r = r;
    }

    public void removeUnselected () {
        for (int i = 0; i < super.getTiles().size(); i++) {
            if (super.getTiles().get(i).highlighted) {
                super.getTiles().remove(i);
                i --;
            }
        }
    }
    
	public void select(Tile t) {
		super.select(t);
	}

	public void display(Graphics g) {
        // g.setColor(AzulPanel.background);
        // g.fillRect(850, 380, 200, 200);
        
        ArrayList<Tile> tiles = super.getTiles();
        int x = 950 - 36 * 5 / 2, y = 480 - 36 * 5 / 2;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                int index = i * 5 + j;
                if (index < tiles.size()) {
                    Tile t = tiles.get(index);
                    t.setCoords(x + 36 * i, y + 36 * j);
                    t.setFactor(.8);
                    t.display(g);
                }
            }
        } 
        
        int [] dx = new int[] {x - (int) (Tile.WIDTH * .8),
                                  x + 36 * 2,
                                  x + 36 * 5 + (int) (Tile.WIDTH * .8),
                                  x + 36 * 2};
        int [] dy = new int[] {y + 36 * 2,
                                  y - (int) (Tile.HEIGHT * .8),
                                  y + 36 * 2,
                                  y + 36 * 5 + (int) (Tile.HEIGHT * .8)};
        ArrayList<Tile> other = new ArrayList<Tile> ();
        System.out.println(firstTile);
        if (firstTile != null) other.add(firstTile);
        for (int i = 25; i < tiles.size(); i++) other.add(tiles.get(i));
        // System.out.println(other);
        // g.setColor(AzulPanel.background);
        // g.fillRect(dx[0] - 5, dy[0] - 5, 850 - dx[0] + 5, 46);
        for (int i = 0; i < other.size(); i++) {
            Tile t = other.get(i);
            // System.out.println(dx[i] + " " + dy[i]);
            // g.setColor(AzulPanel.background);
            // g.fillRect(dx[i] - 5, dy[i] - 5, 850 - dx[i] + 5, 46);
            t.setCoords(dx[i], dy[i]);
            t.setFactor(.8);
            t.display(g);
        }
    }
}
