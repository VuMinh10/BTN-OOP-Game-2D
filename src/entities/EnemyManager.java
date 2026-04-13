package entities;


import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import gamestates.Playing;
import levels.Level;
import utils.LoadSave;
import static utils.Constants.EnemyConstants.*;

public class EnemyManager {
	private Playing playing;
	private BufferedImage[][] werewolfArr, minotaurArr, frostyArr, golemArr, sproutArr, cultistArr;
	private BufferedImage hpBar, hp;
	private ArrayList<Red_werewolf> werewolves = new ArrayList<>();
	public ArrayList<Minotaur> minotaur = new ArrayList<>();
	public ArrayList<Frosty> frosty = new ArrayList<>();
	private ArrayList<Golem> golems = new ArrayList<>();
	private ArrayList<Sprout> sprouts = new ArrayList<>();
	public ArrayList<Cultist> cultist = new ArrayList<>();
	
	public EnemyManager(Playing playing) {
		this.playing = playing;
		loadEnemyImgs();
	}
	
	public void loadEnemies(Level level) {
		werewolves = level.getWolves();
		minotaur = level.getMinotaur();
		frosty = level.getFrosty();
		golems = level.getGolems();
		sprouts = level.getSprouts();
		cultist = level.getCultist();
	}
	
	public void update(int[][] lvlData, Player player) {
		boolean isAnyActive = false;
		for (Red_werewolf w : werewolves) {
			if(w.isActive()) {
				w.update(lvlData, player);
//				isAnyActive = true;
			}
		}
		for (Minotaur w : minotaur) {
			if(w.isActive()) {
				w.update(lvlData, player);
				isAnyActive = true;
			}
		}
		
		for (Frosty w : frosty) {
			if(w.isActive()) {
				w.update(lvlData, player);
				isAnyActive = true;
			}
		}
		
		for (Golem w : golems) {
			if(w.isActive()) {
				w.update(lvlData, player);
//				isAnyActive = true;
			}
		}
		
		for (Sprout w : sprouts) {
			if(w.isActive()) {
				w.update(lvlData, player);
//				isAnyActive = true;
			}
		}
		
		for (Cultist w : cultist) {
			if(w.isActive()) {
				w.update(lvlData, player);
				isAnyActive = true;
			}
		}
		
		if (!isAnyActive)
			playing.setLevelCompleted(true);
	}
	
	public void draw(Graphics g, int xLvlOffset, int yLvlOffset) {
		drawLevel0Enemies(g, xLvlOffset, yLvlOffset);
		drawLevel1Enemies(g, xLvlOffset, yLvlOffset);
		drawLevel2Enemies(g, xLvlOffset, yLvlOffset);
	}
	
	public void drawLevel0Enemies(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (Red_werewolf w : werewolves) {
			if(w.isActive()) {
				g.drawImage(werewolfArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - RED_WEREWOLF_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - RED_WEREWOLF_DRAWOFFSET_Y) - yLvlOffset, RED_WEREWOLF_WIDTH * w.flipW(), RED_WEREWOLF_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
			}		
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
		for (Minotaur w : minotaur) {
			if(w.isActive()) {
				g.drawImage(minotaurArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - MINOTAUR_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - MINOTAUR_DRAWOFFSET_Y) - yLvlOffset, MINOTAUR_WIDTH * w.flipW(), MINOTAUR_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
			}
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
	}
	
	public void drawLevel1Enemies(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (Golem w : golems) {
			if(w.isActive()) {	
				g.drawImage(golemArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - GOLEM_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - GOLEM_DRAWOFFSET_Y) - yLvlOffset, GOLEM_WIDTH * w.flipW(), GOLEM_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
			}
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
		
		for (Frosty w : frosty) {
			if(w.isActive()) {
				g.drawImage(frostyArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - FROSTY_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - FROSTY_DRAWOFFSET_Y) - yLvlOffset, FROSTY_WIDTH * w.flipW(), FROSTY_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
			}
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
	}
	
	public void drawLevel2Enemies(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (Sprout w : sprouts) {
			if(w.isActive()) {
				g.drawImage(sproutArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - SPROUT_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - SPROUT_DRAWOFFSET_Y) - yLvlOffset, SPROUT_WIDTH * w.flipW(), SPROUT_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
			}
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
		
		for (Cultist w : cultist) {
			if(w.isActive()) {
				g.drawImage(cultistArr[w.getEnemyState()][w.getAniIndex()], (int) (w.getHitbox().x - CULTIST_DRAWOFFSET_X) - xLvlOffset + w.flipX(), (int) (w.getHitbox().y - CULTIST_DRAWOFFSET_Y) - yLvlOffset, CULTIST_WIDTH * w.flipW(), CULTIST_HEIGHT, null);
				g.drawImage(hpBar, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, null);
				if(w.currentHealth > 0)
					g.drawImage(hp, (int)((int) (w.hitbox.x) + (int)w.hitbox.width/2.0f - (int)(hpBar.getWidth()/2))- xLvlOffset, (int) w.hitbox.y - yLvlOffset - 10, (int)(hp.getWidth() * w.currentHealth / w.maxHealth), hp.getHeight(), null);
				
			}
//			w.drawHitbox(g, xLvlOffset, yLvlOffset);
//			w.drawAttackBox(g, xLvlOffset, yLvlOffset);
		}
	}
	
	public void checkEnemyHit(Rectangle2D.Float attackBox) {
		Player player = playing.getPlayer();
		for (Red_werewolf w:werewolves) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurt(player.getPlayerDmg(), player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
		
		for (Minotaur w:minotaur) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurt(player.getPlayerDmg(), player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
		
		for (Frosty w:frosty) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurtF(15, player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
		for (Golem w:golems) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurtF(player.getPlayerDmg(), player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
		for (Sprout w:sprouts) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurtF(player.getPlayerDmg(), player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
		for (Cultist w:cultist) {
			if(w.isActive()) {
				if(attackBox.intersects(w.getHitbox()) && w.currentHealth > 0) {
					w.hurtF(player.getPlayerDmg(), player);
					playing.getGame().getAudioPlayer().playHitSound();
					return;
				}
			}
		}
	}
	
	private void loadEnemyImgs() {
		hpBar = LoadSave.GetSpriteAtlas(LoadSave.ENEMY_HEALTH_BAR);
		hp = LoadSave.GetSpriteAtlas(LoadSave.ENEMY_HEALTH_POINTS);
		
		werewolfArr = new BufferedImage[10][9];
		werewolfArr = LoadSave.LoadSingleEnemyImgs(LoadSave.RED_WEREWOLF_SPRITE, werewolfArr, RED_WEREWOLF_WIDTH_DEFAULT, RED_WEREWOLF_HEIGHT_DEFAULT);
		
		minotaurArr = new BufferedImage[10][8];
		minotaurArr = LoadSave.LoadSingleEnemyImgs(LoadSave.MINOTAUR_SPRITE, minotaurArr, MINOTAUR_WIDTH_DEFAULT, MINOTAUR_HEIGHT_DEFAULT);
		
		frostyArr = new BufferedImage[5][16];
		frostyArr = LoadSave.LoadSingleEnemyImgs(LoadSave.FROSTY_SPRITE, frostyArr, FROSTY_WIDTH_DEFAULT, FROSTY_HEIGHT_DEFAULT);
		
		golemArr = new BufferedImage[5][12];
		golemArr = LoadSave.LoadSingleEnemyImgs(LoadSave.GOLEM_SPRITE, golemArr, GOLEM_WIDTH_DEFAULT, GOLEM_HEIGHT_DEFAULT);
		
		sproutArr = new BufferedImage[5][8];
		sproutArr = LoadSave.LoadSingleEnemyImgs(LoadSave.SPROUT_SPRITE, sproutArr, SPROUT_WIDTH_DEFAULT, SPROUT_HEIGHT_DEFAULT);
		
		cultistArr = new BufferedImage[5][6];
		cultistArr = LoadSave.LoadSingleEnemyImgs(LoadSave.CULTIST_SPRITE, cultistArr, CULTIST_WIDTH_DEFAULT, CULTIST_HEIGHT_DEFAULT);
	}
	
	public void resetAllEnemies() {
		for (Red_werewolf w:werewolves) {
			w.resetEnemy();
		}
		for (Minotaur w:minotaur) {
			w.resetEnemy();
		}
		for (Frosty w:frosty) {
			w.resetEnemy();
		}
		for (Golem w:golems) {
			w.resetEnemy();
		}
		for (Sprout w:sprouts) {
			w.resetEnemy();
		}
		for (Cultist w:cultist) {
			w.resetEnemy();
		}
	}
}
