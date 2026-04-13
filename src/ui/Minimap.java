package ui;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;

import gamestates.Playing;
import levels.LevelManager;
import main.Game;
import utils.LoadSave;
import entities.*;

public class Minimap {
	private Playing playing;
	private BufferedImage mark;
	
	public Minimap (Playing playing) {
		this.playing = playing;
		mark = LoadSave.GetSpriteAtlas(LoadSave.MARK);
	}
	
	public void draw(Graphics g) {
		LevelManager levelManager = playing.getLevelManager();
		g.setColor(Color.BLACK);
		g.fillRect(1000, 100 + (int)(levelManager.levelImgs[levelManager.lvlIndex].getHeight()/48) - (int)((levelManager.levelImgs[levelManager.lvlIndex].getWidth()/24) / 2 *Game.SCALE), (int)((levelManager.levelImgs[levelManager.lvlIndex].getWidth()/24) *Game.SCALE), (int)((levelManager.levelImgs[levelManager.lvlIndex].getWidth()/24) *Game.SCALE));
		g.drawImage(levelManager.levelImgs[levelManager.lvlIndex], 1000, 100, (int)((levelManager.levelImgs[levelManager.lvlIndex].getWidth()/24) *Game.SCALE), (int)((levelManager.levelImgs[levelManager.lvlIndex].getHeight()/24) * Game.SCALE), null);
		
		Player player = playing.getPlayer();
		int playerX = (int)player.getHitbox().x;
		int playerY = (int)player.getHitbox().y;
		g.setColor(Color.RED);
		g.fillRect(1000 + (int)(playerX/40), 100 + (int)(playerY/40), 5, 5);
		
		EnemyManager enemyManager = playing.getEnemyManager();
		for (Minotaur w:enemyManager.minotaur) {
			g.setColor(Color.RED);
			g.drawImage(mark, 1000 + (int)(w.getHitbox().x/40), 100 + (int)(w.getHitbox().y/40), 5, 5, null);
		}
		for (Frosty w:enemyManager.frosty) {
			g.setColor(Color.RED);
			g.drawImage(mark, 1000 + (int)(w.getHitbox().x/40), 100 + (int)(w.getHitbox().y/40), 5, 5, null);
		}
		for (Cultist w:enemyManager.cultist) {
			g.setColor(Color.RED);
			g.drawImage(mark, 1000 + (int)(w.getHitbox().x/40), 100 + (int)(w.getHitbox().y/40), 5, 5, null);
		}
	}
}
