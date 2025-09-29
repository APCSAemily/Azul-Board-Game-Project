import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import javax.imageio.*;

public class ArrowButton extends Button {
	public ArrowButton(BufferedImage img1, BufferedImage img2, BufferedImage img3) {
		super(img1, img2, img3);
	}
	
	public boolean inBounds(int x1, int y1) {
		if (!super.inBounds(x1, y1)) return false;
		if (x1 <= super.getX() + super.getWidth() * 3 / 4) 
			return y1 >= super.getY() + super.getHeight() / 4 && y1 <= super.getY() + 3 * super.getHeight() / 4;
		int x = x1 - super.getX() - super.getWidth() * 3 / 4;
		int y = y1 - super.getY() - super.getHeight() / 2;
		if (y < 0) return y >= x - super.getHeight() / 2;
		else return y <= -x + super.getHeight() / 2;
	}

	public boolean isClicked(int x1, int y1) {
		if (!super.isClicked(x1, y1)) return false;
		return super.isEnabled() && inBounds(x1, y1);
	}
}
