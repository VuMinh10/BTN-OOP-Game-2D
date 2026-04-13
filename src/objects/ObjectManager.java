package objects;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

import audio.AudioPlayer;
import entities.Player;
import gamestates.Playing;
import levels.Level;
import utils.LoadSave;
import static utils.Constants.ObjectConstants.*;

public class ObjectManager {

	private Playing playing;
	private BufferedImage[][] potionImgs, containerImgs;
	private ArrayList<Potion> potions;
	private ArrayList<GameContainer> containers;
	private ArrayList<Spike> spikes;

	public ObjectManager(Playing playing) {
		this.playing = playing;
		loadImgs();
	}

	public void checkObjectTouched(Rectangle2D.Float hitbox) {
		for (Potion p : potions)
			if (p.isActive()) {
				if (hitbox.intersects(p.getHitbox())) {
					p.setActive(false);
					applyEffectToPlayer(p);
					playing.getGame().getAudioPlayer().playEffect(AudioPlayer.POTIONS);
				}
			}
	}
	
	public void checkSpikesTouched(Player p) {
		for (Spike s:spikes) {
			if (p.getHitbox().intersects(s.getHitbox())) {
				p.changeHealth(-0.1f);
			}
		}
	}

	public void applyEffectToPlayer(Potion p) {
		if (p.getObjType() == RED_POTION)
			playing.getPlayer().changeHealth(RED_POTION_VALUE);
		else
			playing.getPlayer().changeMaxHealth(BLUE_POTION_VALUE);
	}

	public void checkObjectHit(Rectangle2D.Float attackbox) {
		for (GameContainer gc : containers)
			if (gc.isActive() && !gc.doAnimation) {
				if (gc.getHitbox().intersects(attackbox)) {
					gc.setAnimation(true);
					int type = (int)(Math.random() * 3);
					if (type == 0) continue;
					potions.add(new Potion((int) (gc.getHitbox().x + gc.getHitbox().width / 2), (int) (gc.getHitbox().y - gc.getHitbox().height / 2), type%2 + 1));
				}
			}
	}

	public void loadObjects(Level newLevel) {
		potions = new ArrayList<>(newLevel.getPotions());
		containers = new ArrayList<>(newLevel.getContainers());
		spikes = newLevel.getSpikes();
	}

	private void loadImgs() {
		BufferedImage potionSprite = LoadSave.GetSpriteAtlas(LoadSave.POTION_ATLAS);
		potionImgs = new BufferedImage[2][7];

		for (int j = 0; j < potionImgs.length; j++)
			for (int i = 0; i < potionImgs[j].length; i++)
				potionImgs[j][i] = potionSprite.getSubimage(12 * i, 16 * j, 12, 16);

		BufferedImage containerSprite = LoadSave.GetSpriteAtlas(LoadSave.CONTAINER_ATLAS);
		containerImgs = new BufferedImage[2][8];

		for (int j = 0; j < containerImgs.length; j++)
			for (int i = 0; i < containerImgs[j].length; i++)
				containerImgs[j][i] = containerSprite.getSubimage(64 * i, 48 * j, 64, 48);
	}

	public void update() {	
		for (Potion p : potions)
			if (p.isActive())
				p.update();

		for (GameContainer gc : containers)
			if (gc.isActive())
				gc.update();
	}

	public void draw(Graphics g, int xLvlOffset, int yLvlOffset) {
		drawPotions(g, xLvlOffset, yLvlOffset);
		drawContainers(g, xLvlOffset, yLvlOffset);
		drawSpikes(g, xLvlOffset, yLvlOffset);
	}

	private void drawContainers(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (GameContainer gc : containers)
			if (gc.isActive()) {
				int type = 0;
				if (gc.getObjType() == BARREL)
					type = 1;
				g.drawImage(containerImgs[type][gc.getAniIndex()], (int) (gc.getHitbox().x - gc.getxDrawOffset() - xLvlOffset), (int) (gc.getHitbox().y - gc.getyDrawOffset() - yLvlOffset), CONTAINER_WIDTH,
						CONTAINER_HEIGHT, null);
//				gc.drawHitbox(g, xLvlOffset, yLvlOffset);
			}
	}

	private void drawPotions(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (Potion p : potions)
			if (p.isActive()) {
				int type = 0;
				if (p.getObjType() == RED_POTION)
					type = 1;
				g.drawImage(potionImgs[type][p.getAniIndex()], (int) (p.getHitbox().x - p.getxDrawOffset() - xLvlOffset), (int) (p.getHitbox().y - p.getyDrawOffset() - yLvlOffset), POTION_WIDTH, POTION_HEIGHT,
						null);
			}
	}
	
	private void drawSpikes(Graphics g, int xLvlOffset, int yLvlOffset) {
		for (Spike s : spikes)
			if (s.isActive()) {
//				s.drawHitbox(g, xLvlOffset, yLvlOffset);
			}	
	}

	public void resetAllObjects() {
		loadObjects(playing.getLevelManager().getCurrentLevel());
		
		for (Potion p : potions)
			p.reset();

		for (GameContainer gc : containers)
			gc.reset();
	}

}