package levels;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import entities.Player;
import gamestates.Gamestate;
import main.Game;
import utils.LoadSave;

public class LevelManager {
	private Game game;
	public BufferedImage[] levelImgs;
	private ArrayList<Level> levels;
	public int lvlIndex = 0;
	
	public LevelManager(Game game) {
		this.game = game;
		levelImgs = new BufferedImage[3];
		for (int i = 0; i < LoadSave.LEVELIMGS.length; i++) {
			levelImgs[i] = LoadSave.GetSpriteAtlas(LoadSave.LEVELIMGS[i]);
		} 
		levels = new ArrayList<>();
		buildAllLevels();
	}
	
	public void loadNextLevel() {
		lvlIndex++;
		if(lvlIndex >= levels.size()) {
			lvlIndex = 0;
			Gamestate.state = Gamestate.MENU;
		}
		
		Level newLevel = levels.get(lvlIndex);
		game.getPlaying().getEnemyManager().loadEnemies(newLevel);
		game.getPlaying().getPlayer().loadLvlData(newLevel.getLevelData());
		game.getPlaying().setMaxLvlOffsetX(newLevel.getLvlOffsetX());
		game.getPlaying().setMaxLvlOffsetY(newLevel.getLvlOffsetY());
		game.getPlaying().getObjectManager().loadObjects(newLevel);
	}
	
	private void buildAllLevels() {
		BufferedImage[] allLevels = LoadSave.GetAllLevels();
		for (BufferedImage img:allLevels) {
			levels.add(new Level(img));
		}
	}

	public void draw(Graphics g, int xlvlOffset, int yLvlOffset) {
		g.drawImage(levelImgs[lvlIndex], -xlvlOffset, -yLvlOffset, (int)((levelImgs[lvlIndex].getWidth()/24) * 40 * Game.SCALE), (int)((levelImgs[lvlIndex].getHeight()/24) * 40 * Game.SCALE), null);	
//		g.setColor(Color.BLACK);
//		g.fillRect(1000, 100 + (int)(levelImgs[lvlIndex].getHeight()/48) - (int)((levelImgs[lvlIndex].getWidth()/24) / 2 *Game.SCALE), (int)((levelImgs[lvlIndex].getWidth()/24) *Game.SCALE), (int)((levelImgs[lvlIndex].getWidth()/24) *Game.SCALE));
//		g.drawImage(levelImgs[lvlIndex], 1000, 100, (int)((levelImgs[lvlIndex].getWidth()/24) *Game.SCALE), (int)((levelImgs[lvlIndex].getHeight()/24) * Game.SCALE), null);
	}
	
	public void update() {
		
	}
	
	public Level getCurrentLevel() {
		return levels.get(lvlIndex);
	}
	
	public int getAmountOfLevels() {
		return levels.size();
	}
}
