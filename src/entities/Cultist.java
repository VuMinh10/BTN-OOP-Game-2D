package entities;

import static utils.Constants.Directions.LEFT;
import static utils.Constants.EnemyConstants.*;
import static utils.HelpMethods.CanMoveHere;
import static utils.HelpMethods.GetEntityYPosUnderRoofOrAboveFloor;
import static utils.HelpMethods.IsEntityOnFloor;
import static utils.HelpMethods.IsFloor;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;

import static utils.Constants.Directions.*;

import main.Game;

public class Cultist extends Enemy {
	
	//Attack hitbox
	private int attackBoxOffsetX;
	
	public Cultist(float x, float y) {
		super(x, y, CULTIST_WIDTH, CULTIST_HEIGHT, CULTIST);
		initHitbox(85, 151);
		initAttackBox();
	}
	
	private void initAttackBox() {
		attackBox = new Rectangle2D.Float(x, y, (int)(68 * Game.SCALE), (int)(100 * Game.SCALE));
	}

	public void update(int[][] lvlData, Player player) {
		updateBehavior(lvlData, player);
		updateAnimationTick();
		updateAttackBox();
	}
	
	private void updateAttackBox() {
		if(walkDir == RIGHT) {
			attackBox.x = hitbox.x + hitbox.width - (int)(40*Game.SCALE); 
		}
		else if (walkDir == LEFT) {
			attackBox.x = hitbox.x - attackBox.width + (int)(40*Game.SCALE);
		}
		attackBox.y = hitbox.y + (int)(Game.SCALE * 50);
	}
	
	private void updateBehavior(int[][] lvlData, Player player) {
		if (firstUpdate) {
			firstUpdateCheck(lvlData);
		}

		if (inAir) {
			updateInAir(lvlData);
		} else {
			switch (enemyState) {
			case IDLE:
				enemyState = RUNNING;
				break;
			case RUNNING:
				
				if (canSeePlayer(lvlData, player)) {
					turnTowardsPlayer(player);
					if (isPlayerCloseForAttackForBosses(player, 1))
						newState(ATTACKF);
				}
				move(lvlData);
				break;
			case ATTACKF:
				if (aniIndex == 0)
					attackChecked = false;
				if(aniIndex == 2 && !attackChecked) 
					checkPlayerHit(attackBox, player);
				break;
			case HITF:
				break;
			}
		}

	}
	
	public int flipX() {
		if (walkDir == RIGHT)
			return 0;
		else
			return width;
	}
	
	public int flipW() {
		if (walkDir == RIGHT)
			return 1;
		else 
			return -1;
	}
	
}
