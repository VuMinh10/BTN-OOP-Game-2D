package levels;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import static utils.HelpMethods.*;

import entities.Cultist;
import entities.Frosty;
import entities.Golem;
import entities.Minotaur;
import entities.Red_werewolf;
import entities.Sprout;
import main.Game;
import objects.GameContainer;
import objects.Potion;
import objects.Spike;
import utils.HelpMethods;
import utils.LoadSave;

public class Level {
	
	private BufferedImage img;
	private int[][] lvlData;
	private ArrayList<Red_werewolf> werewolves;
	private ArrayList<Minotaur> minotaur;
	private ArrayList<Frosty> frosty;
	private ArrayList<Golem> golems;
	private ArrayList<Sprout> sprouts;
	private ArrayList<Cultist> cultist;
	private int lvlTilesWide, lvlTilesTall;
	private int maxTilesOffsetX, maxTilesOffsetY;
	private int maxLvlOffsetX, maxLvlOffsetY;
	private Point playerSpawn;
	
	private ArrayList<Potion> potions;
	private ArrayList<GameContainer> containers;
	private ArrayList<Spike> spikes;

	public Level(BufferedImage img) {
		this.img = img;
		createLevelData();
		createEnemies();
		createPotions();
		createContainers();
		createSpikes();
		calcLvlOffsets();
		calcPlayerSpawn();
	}

	private void createSpikes() {
		spikes = HelpMethods.GetSpikes(img);
	}

	private void createContainers() {
		containers = HelpMethods.GetContainers(img);
	}

	private void createPotions() {
		potions = HelpMethods.GetPotions(img);
	}

	private void calcPlayerSpawn() {
		playerSpawn = GetPlayerSpawn(img);
	}

	private void calcLvlOffsets() {
		lvlTilesWide = img.getWidth();
		lvlTilesTall = img.getHeight();
		maxTilesOffsetX = lvlTilesWide - Game.TILES_IN_WIDTH;
		maxTilesOffsetY = lvlTilesTall - Game.TILES_IN_HEIGHT;
		maxLvlOffsetX = Game.TILES_SIZE * maxTilesOffsetX;
		maxLvlOffsetY = Game.TILES_SIZE * maxTilesOffsetY;
	}

	private void createEnemies() {
		werewolves = GetWolves(img);
		minotaur = GetMinotaur(img);	
		frosty = GetFrosty(img);
		golems = GetGolems(img);
		sprouts = GetSprouts(img);
		cultist = GetCultist(img);
	}

	private void createLevelData() {
		lvlData = GetLevelData(img);
	}

	public int getSpriteIndex(int x, int y) {
		return lvlData[y][x];
	}
	
	public int[][] getLevelData() {
		return lvlData;
	}
	
	public int getLvlOffsetX() {
		return maxLvlOffsetX;
	}
	
	public int getLvlOffsetY() {
		return maxLvlOffsetY;
	}
	
	public ArrayList<Red_werewolf> getWolves(){
		return werewolves;
	}
	
	public ArrayList<Minotaur> getMinotaur() {
		return minotaur;
	}
	
	public ArrayList<Frosty> getFrosty() {
		return frosty;
	}
	
	public ArrayList<Golem> getGolems() {
		return golems;
	}
	
	public ArrayList<Sprout> getSprouts() {
		return sprouts;
	}
	
	public ArrayList<Cultist> getCultist() {
		return cultist;
	}
	
	public ArrayList<Potion> getPotions() {
		return potions;
	}
	
	public ArrayList<Spike> getSpikes() {
		return spikes;
	}
	
	public ArrayList<GameContainer> getContainers() {
		return containers;
	}
	
	public Point getPlayerSpawn() {
		return playerSpawn;
	}
}
