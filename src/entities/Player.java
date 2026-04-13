package entities;

import static utils.Constants.Directions.DOWN;
import static utils.Constants.Directions.LEFT;
import static utils.Constants.Directions.RIGHT;
import static utils.Constants.Directions.UP;
import static utils.Constants.GRAVITY;
import static utils.Constants.PlayerConstants.GetSpriteAmount;
import static utils.Constants.PlayerConstants.*;
import static utils.HelpMethods.*;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import audio.AudioPlayer;
import gamestates.Playing;
import levels.LevelManager;
import main.Game;
import utils.LoadSave;

public class Player extends Entity {
	private int aniTick, aniIndex, aniSpeed = 16;
	private int playerAction = IDLE;
	private boolean left, right, jump;
	private boolean moving = false, attacking = false;
	private float playerSpeed = 2.0f;
	private BufferedImage[][] animations;
	private float xDrawOffset = 100 * Game.SCALE;
	private float yDrawOffset = 101 * Game.SCALE;
	private int flipX = 0;
	private int flipW = 1;
	
	// Gravity
	private float jumpSpeed = -3.25f * Game.SCALE;
	private float fallSpeedAfterCollision = 0.5f * Game.SCALE;
	
	private int[][] lvlData;
	
	// Health Bar
	private BufferedImage health, hpbg, hpicon;

	private int statusBarWidth = (int) (19 * 4 * Game.SCALE);
	private int statusBarHeight = (int) (19 * 4 * Game.SCALE);
	private int statusBarX = (int) (40 * Game.SCALE);
	private int statusBarY = (int) (20 * Game.SCALE);

	private int healthBarBGWidth = (int) (57 * 4 * Game.SCALE);
	private int healthBarBGHeight = (int) (6 * 4 * Game.SCALE);
	private int healthBarBGXStart = (int) (116 * Game.SCALE);
	private int healthBarBGYStart = (int) (46 * Game.SCALE);
	
	private int healthBarWidth = (int) (56 * 4 * Game.SCALE);
	private int healthBarHeight = (int) (4 * 4 * Game.SCALE);
	private int healthBarXStart = (int) (116 * Game.SCALE);
	private int healthBarYStart = (int) (50 * Game.SCALE);

	private int healthWidth = healthBarWidth;
	private int healthBGWidth = healthBarBGWidth;
	
	// Stamina Bar
	private BufferedImage staminaBar, staminaImg;
	
	private int staminaBarWidth = (int) (61 * 3 * Game.SCALE);
	private int staminaBarHeight = (int) (8 * 3 * Game.SCALE);
	private int staminaBarXStart = (int) (117 * Game.SCALE);
	private int staminaBarYStart = (int) (74 * Game.SCALE);
	
	private int staminaWidth = (int) (59 * 3 * Game.SCALE);
	private int staminaHeight = (int) (6 * 3 * Game.SCALE);
	private int staminaXStart = (int) (120 * Game.SCALE);
	private int staminaYStart = (int) (77 * Game.SCALE);
	
	private int basePowerGrowSpeed = 15;
	private int powerGrowSpeed = basePowerGrowSpeed;
	private int powerGrowTick;
	private int powerWidth = staminaWidth;
	private int powerMaxValue = 200;
	public int powerValue = powerMaxValue; 
	
	private boolean attackChecked = false;
	private boolean powerAttackActive = false;
	private int powerAttackTick;
	
	// XP Bar
	private BufferedImage xpBar, xpImg;
	
	private int xpBarWidth = (int) (80 * 3 * Game.SCALE);
	private int xpBarHeight = (int) (9 * 3 * Game.SCALE);
	private int xpBarXStart = (int) (60 * Game.SCALE);
	private int xpBarYStart = (int) (650 * Game.SCALE);
	
	private int levelWidth = (int) (64 * 3 * Game.SCALE);
	private int xpHeight = (int) (5 * 3 * Game.SCALE);
	private int xpXStart = (int) (84 * Game.SCALE);
	private int xpYStart = (int) (656 * Game.SCALE);
	
	private int currentXP = 0;
	private int currentLevel = 0;
	private int xpWidth = 0;
	
	private int[] Levels = new int[100];
	private int[] eachLevels = new int[100];
	
	public void loadLevelXp() {
		eachLevels[0] = 0;
		eachLevels[1] = 100;
		for (int i = 2; i < 100; i++) {
			eachLevels[i] = (int)(eachLevels[i - 1] * 1.2f);
		}
		for (int i = 1; i < 100; i++) {
			Levels[i] += (eachLevels[i] + Levels[i - 1]);
		}
	}
	
	private int baseDmg = 15;
	private Playing playing;
	
	public Player(float x, float y, int width, int height, Playing playing) {
		super(x, y, width, height);
		this.playing = playing;
		this.baseHealth = 100.0f;
		this.maxHealth = baseHealth;
		this.currentHealth = maxHealth;
		this.prevHealth = baseHealth;
		loadAnimations();
		initHitbox(41, 40);
		initAttackBox();
		loadLevelXp();
	}
	
	public void setSpawn(Point spawn) {
		this.x = spawn.x;
		this.y = spawn.y;
		hitbox.x = x;
		hitbox.y = y;
	}
	
	private void initAttackBox() {
		attackBox = new Rectangle2D.Float(x, y, (int)(60 * Game.SCALE), (int)(40 * Game.SCALE));
		
	}

	private void loadAnimations() {
		animations = LoadSave.GetPlayerAtlas();
		health = LoadSave.GetSpriteAtlas(LoadSave.HEALTH_POINTS);
		hpbg = LoadSave.GetSpriteAtlas(LoadSave.HPBG);
		hpicon = LoadSave.GetSpriteAtlas(LoadSave.HPICON);
		staminaBar = LoadSave.GetSpriteAtlas(LoadSave.STAMINA_BAR);
		staminaImg = LoadSave.GetSpriteAtlas(LoadSave.STAMINA);
		xpBar = LoadSave.GetSpriteAtlas(LoadSave.XPBAR);
		xpImg = LoadSave.GetSpriteAtlas(LoadSave.XP);
	}
	
	public boolean isLeft() {
		return left;
	}

	public void setLeft(boolean left) {
		this.left = left;
	}

	public boolean isRight() {
		return right;
	}

	public void setRight(boolean right) {
		this.right = right;
	}

	public void update() {
		updateHealthBar();
		updatePowerBar();
		updateLevel();
		updateXPBar();
		updateStaminaRegen();
		if (currentHealth <= 0) {
			if(playerAction != DEAD) {
				playerAction = DEAD;
				aniTick = 0;
				aniIndex = 0;
				playing.setPlayerDying(true);
				playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DEATH);
			}
			else if (aniIndex == GetSpriteAmount(DEAD) - 1 && aniTick >= aniSpeed - 1) {
				playing.setGameOver(true);
				playing.getGame().getAudioPlayer().stopSong();
			}
			else {
				updateAnimationTick();
			}
			
			return;
		}
		updateAttackBox();
		
		updatePos();
		if(moving) {
			checkPotionTouched();
			if(powerAttackActive) {
				powerAttackTick++;
				if(powerAttackTick >= 35) {
					powerAttackActive = false;
					powerAttackTick = 0;
				}
			}
		}
		checkSpikesTouched();
		if(attacking) {
			checkAttack();
		}
		updateAnimationTick();
    	setAnimation();
    	
	}
	
	private void checkPotionTouched() {
		playing.checkPotionTouched(hitbox);
	}
	
	private void checkSpikesTouched() {
		playing.checkSpikesTouched(this);
	}

	private void checkAttack() {
		if(attackChecked || aniIndex != 2) {
			return;
		}
		attackChecked = true;
		
		playing.checkEnemyHit(attackBox);
		playing.checkObjectHit(attackBox);
		playing.getGame().getAudioPlayer().playAttackSound();
	}

	private void updateAttackBox() {
		if(right) {
			attackBox.x = hitbox.x + hitbox.width + (int)(Game.SCALE * 10); 
		}
		else if (left) {
			attackBox.x = hitbox.x - attackBox.width - (int)(Game.SCALE * 10);
		}
		attackBox.y = hitbox.y - (int)(Game.SCALE * 10);
	}

	private void updateHealthBar() {
		healthWidth = (int)((currentHealth / (float)baseHealth) * healthBarWidth);
		healthBGWidth = (int)((maxHealth / (float)baseHealth) * healthBarBGWidth);
	}
	
	private void updatePowerBar() {
		powerWidth = (int)((powerValue / (float)powerMaxValue) * staminaWidth);
		powerGrowTick++;
		if (powerGrowTick >= powerGrowSpeed) {
			powerGrowTick = 0;
			changePower(1);
		}
	}
	
	private void updateLevel() {
		while (Levels[currentLevel + 1] <= currentXP)
			currentLevel++;
	}
	
	private void updateStaminaRegen() {
		powerGrowSpeed = basePowerGrowSpeed + (int)(0.5f * currentLevel);
	}
	
	private void updateXPBar() {
		int xpProgress = currentXP - Levels[currentLevel];
		xpWidth = (int)((xpProgress/(float)eachLevels[currentLevel + 1]) * levelWidth);
	}

	public void render(Graphics g, int xLvlOffset, int yLvlOffset) {
		g.drawImage(animations[playerAction][aniIndex], (int) (hitbox.x - xDrawOffset) + flipX - xLvlOffset, (int) (hitbox.y - yDrawOffset) - yLvlOffset, width*flipW, height, null);
		drawUI(g);
		//debug
//		drawHitbox(g, xLvlOffset, yLvlOffset);
//		drawAttackBox(g, xLvlOffset, yLvlOffset);
	}

	private void drawUI(Graphics g) {
		g.drawImage(hpicon, statusBarX, statusBarY, statusBarWidth, statusBarHeight, null);
		g.drawImage(hpbg, healthBarBGXStart, healthBarBGYStart, healthBGWidth, healthBarBGHeight, null);
		g.drawImage(health, healthBarXStart, healthBarYStart, healthWidth, healthBarHeight, null);
		g.drawImage(staminaBar, staminaBarXStart, staminaBarYStart, staminaBarWidth, staminaBarHeight, null);
		if(powerValue > 0) {
			BufferedImage currentStamina = staminaImg.getSubimage(0, 0, Math.max((int)(powerWidth/3), 1), 6);
			g.drawImage(currentStamina, staminaXStart, staminaYStart, powerWidth, staminaHeight, null);
		}
		g.drawImage(xpBar, xpBarXStart, xpBarYStart, xpBarWidth, xpBarHeight, null);
		g.drawImage(xpImg, xpXStart, xpYStart, xpWidth, xpHeight, null);
		System.out.println(currentXP + " " + currentLevel);
		
		g.setColor(Color.BLACK);
		g.fillRect(15, 649, 40, 30);
		
		g.setColor(Color.WHITE);
		if(currentLevel > 9)
			g.drawString(String.valueOf(currentLevel), 28, 667);
		else g.drawString(String.valueOf(currentLevel), 31, 667);
	}

	private void updatePos() {
    	moving = false;

		if (jump)
			jump();
		
		if(!inAir)
			if (!powerAttackActive)
				if((!left&& !right) || (right && left)) return;

		float xSpeed = 0;

		if (left) {
			xSpeed -= playerSpeed;
			flipX = width;
			flipW = -1;
		}
		if (right) {
			xSpeed += playerSpeed;
			flipX = 0;
			flipW = 1;
		}
		
		if(powerAttackActive) {
			if(!left && !right) {
				if (flipW == -1)
					xSpeed = -playerSpeed;
				else xSpeed = playerSpeed;
			}
			
			xSpeed *= 3;
		}
		
		if (!inAir)
			if (!IsEntityOnFloor(hitbox, lvlData))
				inAir = true;

		if (inAir) {
			if (CanMoveHere(hitbox.x, hitbox.y + airSpeed, hitbox.width, hitbox.height, lvlData)) {
				hitbox.y += airSpeed;
				airSpeed += GRAVITY;
				updateXPos(xSpeed);
			} else {
				hitbox.y = GetEntityYPosUnderRoofOrAboveFloor(hitbox, airSpeed);
				if (airSpeed > 0)
					resetInAir();
				else
					airSpeed = fallSpeedAfterCollision;
				updateXPos(xSpeed);
			}

		} else	
			updateXPos(xSpeed);
		moving = true;
    }
    
    private void jump() {
		if (inAir) return;
		playing.getGame().getAudioPlayer().playEffect(AudioPlayer.JUMP);
		inAir = true;
		airSpeed = jumpSpeed;
	}

	private void resetInAir() {
		inAir = false;
		airSpeed = 0;
	}

	private void updateXPos(float xSpeed) {
    	if (CanMoveHere(hitbox.x + xSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData)) {
			hitbox.x += xSpeed;
		}
    	else {
    		hitbox.x = GetEntityXPosNextToWall(hitbox, xSpeed);
    		if (powerAttackActive) {
    			powerAttackActive = false;
    			powerAttackTick = 0;
    		}
    	}
	}
	
	public void setPrevHealth(float maxHealth) {
		this.prevHealth = maxHealth;
	}
	
	public float getMaxHealth() {
		return this.maxHealth;
	}
	
	public int getPlayerDmg() {
		return baseDmg + (int)(0.07f * currentLevel * baseDmg);
	}
	
	public void changeHealth(float f) {
		if (f < -1) {
			currentHealth += (f + (0.5f * currentLevel));
		}
		currentHealth += f;
		if (currentHealth <= 0) {
			currentHealth = 0;
//			gameOver();
		}
		else if (currentHealth >= maxHealth) {
			currentHealth = maxHealth;
		}
	}
	
	public void changeMaxHealth(int value) {
		maxHealth += value;
		if (maxHealth >= 400) {
			maxHealth = 400;
		}
	}
	
	public void changePower(int value) {
		powerValue += value;
		if (powerValue >= powerMaxValue) {
			powerValue = powerMaxValue;
		}
		else if(powerValue <= 0) {
			powerValue = 0;
		}
	}
	
	public void changeXP(int value) {
		currentXP += value;
	}

	private void updateAnimationTick() {
		aniTick++;
		if (aniTick >= aniSpeed) {
			aniTick = 0;
			aniIndex = (aniIndex + 1)%GetSpriteAmount(playerAction);
			if (aniIndex == 0) {
				attacking = false;
				attackChecked = false;
			}
		}
	}
    
    private void setAnimation() {
		
    	int startAni = playerAction;
    	
		if (moving) playerAction = RUNNING;
		else playerAction = IDLE;
		
		if (inAir) {
			if (airSpeed < 0)
				playerAction = JUMP;
			else
				playerAction = FALLING;
		}
		
		if (attacking) playerAction = ATTACK1;
		
		if (startAni != playerAction) resetAniTick();
	}

	private void resetAniTick() {
		aniTick = 0;
		aniIndex = 0;
	}
	
	public void loadLvlData(int[][] lvlData) {
		this.lvlData = lvlData;
		if(!IsEntityOnFloor(hitbox, lvlData)) inAir = true;
	}

	public void resetDirBooleans() {
		left = false;
		right = false;
	}
	
	public void setAttack(boolean attacking) {
		if(attacking && powerValue >= 20) {
			this.attacking = attacking;	
			changePower(-20 + currentLevel*2);
		}
	}
	
	public void setJump(boolean jump) {
		this.jump = jump;	
	}

	public void resetAll() {
		resetDirBooleans();
		inAir = false;
		attacking = false;
		moving = false;
		airSpeed = 0f;
		playerAction = IDLE;
		maxHealth = prevHealth;
		currentHealth = maxHealth;
		powerValue = powerMaxValue;
		
		hitbox.x = x;
		hitbox.y = y;
		
		if(!IsEntityOnFloor(hitbox, lvlData)) inAir = true;
	}

	public void powerAttack() {
		if(powerAttackActive) return;
		if(powerValue >= 60) {
			powerAttackActive = true;
			playing.getGame().getAudioPlayer().playEffect(AudioPlayer.DASH);
			changePower(-60 + currentLevel*2);
		}
	}
	
	public int getLevel() {
		return currentLevel;
	}
}