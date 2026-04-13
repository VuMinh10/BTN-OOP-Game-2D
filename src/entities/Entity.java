package entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;

import main.Game;

public abstract class Entity {

	public float x, y;
	protected int width, height;
	protected Rectangle2D.Float hitbox;
	protected float airSpeed;
	protected boolean inAir = false;
	protected float baseHealth;
	protected float prevHealth;
	protected float maxHealth;
	protected float currentHealth;
	protected Rectangle2D.Float attackBox;

	public Entity(float x, float y, int width, int height) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;

	}
	
	protected void drawAttackBox(Graphics g, int xLvlOffset, int yLvlOffset) {
		g.setColor(Color.red);
		g.drawRect((int)(attackBox.x - xLvlOffset), (int)(attackBox.y - yLvlOffset), (int)attackBox.width, (int)attackBox.height);
	}

	protected void drawHitbox(Graphics g, int xLvlOffset, int yLvlOffset) {
		// For debugging the hitbox
		g.setColor(Color.PINK);
		g.drawRect((int) hitbox.x - xLvlOffset, (int) hitbox.y - yLvlOffset, (int) hitbox.width, (int) hitbox.height);

	}

	protected void initHitbox(int width, int height) {
		hitbox = new Rectangle2D.Float(x, y,(int)(width * Game.SCALE), (int)(height * Game.SCALE));
	}

	public Rectangle2D.Float getHitbox() {
		return hitbox;
	}

}