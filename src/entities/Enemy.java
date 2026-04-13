package entities;

import static utils.Constants.EnemyConstants.*;
import static utils.Constants.GRAVITY;
import static utils.HelpMethods.*;

import java.awt.geom.Rectangle2D;

import static utils.Constants.Directions.*;

import main.Game;

public abstract class Enemy extends Entity {
	protected int aniIndex, enemyState, enemyType;
	protected int aniTick, aniSpeed = 25;
	protected boolean firstUpdate = true;
	protected float walkSpeed = 0.35f * Game.SCALE;
	protected int walkDir = LEFT;
	protected int tileY, tileYUnder;
	protected float attackDistance = Game.TILES_SIZE;
	protected boolean active = true;
	protected boolean attackChecked;

	public Enemy(float x, float y, int width, int height, int enemyType) {
		super(x, y, width, height);
		this.enemyType = enemyType;
		maxHealth = GetMaxHealth(enemyType);
		currentHealth = maxHealth;
	}

	protected void firstUpdateCheck(int[][] lvlData) {
		if (!IsEntityOnFloor(hitbox, lvlData))
			inAir = true;
		firstUpdate = false;
	}

	protected void updateInAir(int[][] lvlData) {
		if (CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData)) {
			hitbox.y += airSpeed;
			airSpeed += GRAVITY;
		} else {
			inAir = false;
			hitbox.y = GetEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
			tileY = (int) (hitbox.y / Game.TILES_SIZE);
			tileYUnder = (int)((hitbox.y + hitbox.height) / Game.TILES_SIZE);
		}
	}

	protected void move(int[][] lvlData) {
		float xSpeed = 0;

		if (walkDir == LEFT)
			xSpeed = -walkSpeed;
		else
			xSpeed = walkSpeed;

		if (CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData))
			if (IsFloor(hitbox, xSpeed, lvlData)) {
				hitbox.x += xSpeed;
				return;
			}

		changeWalkDir();
	}

	protected void turnTowardsPlayer(Player player) {
		if (player.hitbox.x > hitbox.x)
			walkDir = RIGHT;
		else
			walkDir = LEFT;
	}

	protected boolean canSeePlayer(int[][] lvlData, Player player) {
		int playerTileY = (int) (player.getHitbox().y / Game.TILES_SIZE);
		if (playerTileY >= tileY && playerTileY <= tileYUnder)
			if (isPlayerInRange(player)) {
				if (IsSightClear(lvlData, hitbox, player.hitbox, tileY))
					return true;
			}

		return false;
	}

	protected boolean isPlayerInRange(Player player) {
//		int absValue = (int) Math.abs(player.hitbox.x - hitbox.x);
//		return absValue <= attackDistance * 5;
		
		int playerX = (int)player.hitbox.x;
		if (playerX < hitbox.x) {
			return (hitbox.x - playerX) <= attackDistance * 5;
		}
		if (playerX > hitbox.x + hitbox.width) {
			return (playerX - hitbox.x - hitbox.width)  <= attackDistance * 5;
		}
		if (playerX >= hitbox.x && playerX <= hitbox.x + hitbox.width) {
			return true;
		}
		return false;
	}

	protected boolean isPlayerCloseForAttack(Player player) {
		int playerX = (int)player.hitbox.x;
		if (playerX < hitbox.x) {
			return (hitbox.x - playerX) <= attackDistance;
		}
		if (playerX > hitbox.x + hitbox.width) {
			return (playerX + player.hitbox.width - hitbox.x - hitbox.width)  <= attackDistance;
		}
		if (playerX >= hitbox.x && playerX <= hitbox.x + hitbox.width) {
			return true;
		}
		return false;
	}
	
	protected boolean isPlayerCloseForAttackForBosses(Player player, int multiplier) {
//		int absValue = (int) Math.abs(player.hitbox.x - hitbox.x);
//		return absValue <= attackDistance * multiplier;
		int playerX = (int)player.hitbox.x;
		if (playerX < hitbox.x) {
			return (hitbox.x - playerX) <= attackDistance * multiplier;
		}
		if (playerX > hitbox.x + hitbox.width) {
			return (playerX - hitbox.x - hitbox.width)  <= attackDistance * multiplier;
		}
		if (playerX >= hitbox.x && playerX <= hitbox.x + hitbox.width) {
			return true;
		}
		return false;
	}

	protected void newState(int enemyState) {
		this.enemyState = enemyState;
		aniTick = 0;
		aniIndex = 0;
	}

	public void hurt (int amount, Player player) {
		currentHealth -= amount;
		if (currentHealth <= 0) {
			newState(DEAD);
			player.changeXP(GetEnemyXP(enemyType));
		}
		else newState(HIT);
	}
	
	public void hurtF (int amount, Player player) {
		currentHealth -= amount;
		if (currentHealth <= 0) {
			newState(DEADF);
			player.changeXP(GetEnemyXP(enemyType));
		}
		else newState(HITF);
	}
	
	protected void checkPlayerHit(Rectangle2D.Float attackBox, Player player) {
		if(attackBox.intersects(player.hitbox))
			player.changeHealth(-GetEnemyDmg(enemyType));
		attackChecked = true;
	}
	
	protected void updateAnimationTick() {
		aniTick++;
		if (aniTick >= aniSpeed) {
			aniTick = 0;
			aniIndex++;
			if (aniIndex >= GetSpriteAmount(enemyType, enemyState)) {
				aniIndex = 0;
				
				switch (enemyState) {
				case ATTACKF, HITF -> enemyState = IDLE;
				case ATTACK, HIT-> enemyState = IDLE;
				case DEADF -> active = false;
				case DEAD -> active = false;
				}
			}
		}
	}

	protected void changeWalkDir() {
		if (walkDir == LEFT)
			walkDir = RIGHT;
		else
			walkDir = LEFT;

	}
	
	public void resetEnemy() {
		hitbox.x = x;
		hitbox.y = y;
		firstUpdate = true;
		currentHealth = maxHealth;
		newState(IDLE);
		active = true;
		airSpeed = 0;
	}

	public int getAniIndex() {
		return aniIndex;
	}

	public int getEnemyState() {
		return enemyState;
	}
	
	public boolean isActive() {
		return active;
	}

}