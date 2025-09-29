import javax.swing.*;
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

import javax.imageio.*;

public class Player {
	public int points, bonus;
	private int leaderboardPos;
	private Gameboard board;
	private static int playerCnt = 0;
	private int playerNum;
	public boolean hasFirstTile = false;
	
	public Player(){
		board=new Gameboard(this);
		playerNum = 1 + playerCnt;
		playerCnt++;
	}

	public boolean hasFirstTile() {
		return false;
	}

	public void addPoints(int x) {
		points += x;
		if (points < 0) points = 0;
	}

	public int getPoints() {
		return points;
	}
	
	public int getPosition() {
		return leaderboardPos;
	}
	
	public Gameboard getBoard(){
		return board;
	}
	
	public void changePosition(int x) { // if x is positive, the player will move up the leaderboard, if negative, player will move down the leaderboard
		points-=x;
	}
	
	public String toString() {
		return "Player " + playerNum + "\t\t\t\tPoints: " + points;
	}
}
