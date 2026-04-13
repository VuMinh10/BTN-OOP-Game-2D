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

public class Red_werewolf extends Enemy {
	
	//Attack hitbox
	private int attackBoxOffsetX;
	
	public Red_werewolf(float x, float y) {
		super(x, y, RED_WEREWOLF_WIDTH, RED_WEREWOLF_HEIGHT, RED_WEREWOLF);
		initHitbox(60, 76);
		initAttackBox();
	}
	
	private void initAttackBox() {
		attackBox = new Rectangle2D.Float(x, y, (int)(40 * Game.SCALE), (int)(70 * Game.SCALE));
	}

	public void update(int[][] lvlData, Player player) {
		updateBehavior(lvlData, player);
		updateAnimationTick();
		updateAttackBox();
	}
	
	private void updateAttackBox() {
		if(walkDir == RIGHT) {
			attackBox.x = hitbox.x + hitbox.width - (int)(20*Game.SCALE); 
		}
		else if (walkDir == LEFT) {
			attackBox.x = hitbox.x - attackBox.width + (int)(20*Game.SCALE);
		}
		attackBox.y = hitbox.y - (int)(Game.SCALE * 10);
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
					if (isPlayerCloseForAttack(player))
						newState(ATTACK);
				}
				move(lvlData);
				break;
			case ATTACK:
				if (aniIndex == 0)
					attackChecked = false;
				if(aniIndex == 2 && !attackChecked) 
					checkPlayerHit(attackBox, player);
				break;
			case HIT:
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
