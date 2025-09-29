import java.util.ArrayList;
import java.util.Collections;

public class Bag {
	// ArrayList with bag of all tiles in game
	public ArrayList <Tile> tileBag = new ArrayList <Tile> ();
	
	public Bag() { fillTileBag(); }
	
	//Fill bag of tiles with 20 tiles of each color
	public void fillTileBag() {
		for(int i = 0; i < 100; i++) {
			if (i < 20) tileBag.add(new Tile(0));
			else if (i < 40) tileBag.add(new Tile(1));
			else if (i < 60) tileBag.add(new Tile(2));
			else if (i < 80) tileBag.add(new Tile(3));
			else tileBag.add(new Tile(4));
		}
		
		Collections.shuffle(tileBag);
	}
	
	public Tile removeTile() {
		return tileBag.remove(0);
	}
}
