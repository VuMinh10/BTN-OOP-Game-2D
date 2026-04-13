package gamestates;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.geom.Rectangle2D;

import entities.EnemyManager;
import entities.Player;
import levels.LevelManager;
import main.Game;
import objects.ObjectManager;
import ui.GameOverOverlay;
import ui.LevelCompletedOverlay;
import ui.Minimap;
import ui.PauseOverlay;

public class Playing extends State implements Statemethods{
	private Player player;
	private LevelManager levelManager;
	private EnemyManager enemyManager;
	private ObjectManager objectManager;
	private PauseOverlay pauseOverlay; 
	private GameOverOverlay gameOverOverlay;
	private LevelCompletedOverlay levelCompletedOverlay;
	private Minimap minimap;
	private boolean paused = false;
	
	private int xLvlOffset;
	private int yLvlOffset;
	private int leftBorder = (int)(0.5 * Game.GAME_WIDTH);
	private int rightBorder = (int)(0.5 * Game.GAME_WIDTH);
	private int leftBorderY = (int)(0.5 * Game.GAME_HEIGHT);
	private int rightBorderY = (int)(0.5 * Game.GAME_HEIGHT);
	private int maxLvlOffsetX;
	private int maxLvlOffsetY;
	
	private boolean gameOver;
	private boolean lvlCompleted;
	private boolean playerDying;
	
	public Playing(Game game) {
		super(game);
		initClasses();
		
		calcLvlOffset(); 
		loadStartLevel();
	}
	
	public void loadNextLevel() {
		resetAll();
		levelManager.loadNextLevel();
		player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
	}
	
	private void loadStartLevel() {
		enemyManager.loadEnemies(levelManager.getCurrentLevel());
		objectManager.loadObjects(levelManager.getCurrentLevel());
	}
	private void calcLvlOffset() {
		maxLvlOffsetX = levelManager.getCurrentLevel().getLvlOffsetX();
		maxLvlOffsetY = levelManager.getCurrentLevel().getLvlOffsetY();
	}
	private void initClasses() {
		levelManager = new LevelManager(game);
		enemyManager = new EnemyManager(this);
		objectManager = new ObjectManager(this);
		player = new Player(200, 200, (int) (240 * Game.SCALE), (int) (240 * Game.SCALE), this);
		player.loadLvlData(levelManager.getCurrentLevel().getLevelData());
		player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
		pauseOverlay = new PauseOverlay(this);
		gameOverOverlay = new GameOverOverlay(this);
		levelCompletedOverlay = new LevelCompletedOverlay(this);
		minimap = new Minimap(this);
	}
	@Override
	public void update() {
		if (paused) {
			pauseOverlay.update();
		} else if (lvlCompleted) {
			levelCompletedOverlay.update();
			setPrevHealth();
		} else if (gameOver){
			gameOverOverlay.update();
		} else if(playerDying) {
			player.update();
		} else {
			levelManager.update();
			objectManager.update();
			player.update();
			enemyManager.update(levelManager.getCurrentLevel().getLevelData(), player);
			checkCloseToBorder();
		}
	}

	private void checkCloseToBorder() {
		int playerX = (int) player.getHitbox().x;
		int diff = playerX - xLvlOffset;

		if (diff > rightBorder)
			xLvlOffset += diff - rightBorder;
		else if (diff < leftBorder)
			xLvlOffset += diff - leftBorder;

		if (xLvlOffset > maxLvlOffsetX)
			xLvlOffset = maxLvlOffsetX;
		else if (xLvlOffset < 0)
			xLvlOffset = 0;
		
		int playerY = (int) player.getHitbox().y;
		int diffY = playerY - yLvlOffset;
		if (diffY > rightBorderY)
			yLvlOffset += diffY - rightBorderY;
		else if (diffY < leftBorderY)
			yLvlOffset += diffY - leftBorderY;

		if (yLvlOffset > maxLvlOffsetY)
			yLvlOffset = maxLvlOffsetY;
		else if (yLvlOffset < 0)
			yLvlOffset = 0;
	}
	@Override
	public void draw(Graphics g) {
		levelManager.draw(g, xLvlOffset, yLvlOffset);
		enemyManager.draw(g, xLvlOffset, yLvlOffset);		
		objectManager.draw(g, xLvlOffset, yLvlOffset);
		player.render(g, xLvlOffset, yLvlOffset);
		minimap.draw(g);
		
		if (paused) {
			g.setColor(new Color(0, 0, 0, 150));
			g.fillRect(0, 0, Game.GAME_WIDTH, Game.GAME_HEIGHT);
			pauseOverlay.draw(g); 
		}
		else if (gameOver) {
			gameOverOverlay.draw(g); 
		}
		else if (lvlCompleted)
			levelCompletedOverlay.draw(g);
	}
	
	public void resetAll() {
		gameOver = false;
		paused = false;
		lvlCompleted = false;
		playerDying = false;
		player.resetAll();
		enemyManager.resetAllEnemies();
		objectManager.resetAllObjects();
	}
	
	public void setPrevHealth() {
		float maxHealth = player.getMaxHealth();
		player.setPrevHealth(maxHealth);
	}
	
	public void setGameOver(boolean gameOver) {
		this.gameOver = gameOver;
	}
	
	public void checkEnemyHit(Rectangle2D.Float attackBox) {
		enemyManager.checkEnemyHit(attackBox);
	}
	
	public void checkPotionTouched(Rectangle2D.Float hitbox) {
		objectManager.checkObjectTouched(hitbox);
	}
	
	public void checkSpikesTouched(Player p) {
		objectManager.checkSpikesTouched(p);
	}
	
	public void checkObjectHit(Rectangle2D.Float attackBox) {
		objectManager.checkObjectHit(attackBox);
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		if(!gameOver)
			if (e.getButton() == MouseEvent.BUTTON1)
				player.setAttack(true);
			if(e.getButton() == MouseEvent.BUTTON3)
				player.powerAttack();
	}
	
	public void keyPressed(KeyEvent e) {
		if (gameOver)
			gameOverOverlay.keyPressed(e);
		else
			switch (e.getKeyCode()) {
			case KeyEvent.VK_A:
				player.setLeft(true);
				break; 
			case KeyEvent.VK_D:
				player.setRight(true);
				break;
	//		case KeyEvent.VK_W:
	//			player.setUp(true);
	//			break;
	//		case KeyEvent.VK_S:
	//			player.setDown(true);
	//			break;
			case KeyEvent.VK_SPACE:
				player.setJump(true);
				break;
			case KeyEvent.VK_ESCAPE:
				paused = !paused;
				break;
			}
	}
		
	@Override
	public void keyReleased(KeyEvent e) {
		if (!gameOver)
			switch (e.getKeyCode()) {
			case KeyEvent.VK_A:
				player.setLeft(false);
				break; 
			case KeyEvent.VK_D:
				player.setRight(false);
				break;
	//		case KeyEvent.VK_W:
	//			player.setUp(false);
	//			break;
	//		case KeyEvent.VK_S:
	//			player.setDown(false);
	//			break;
			case KeyEvent.VK_SPACE:
				player.setJump(false);
				break;
			}
	}
	public void mouseDragged(MouseEvent e) {
		if (!gameOver)
			if (paused)
				pauseOverlay.mouseDragged(e);
	}

	@Override
	public void mousePressed(MouseEvent e) {
		if (!gameOver) {
			if (paused)
				pauseOverlay.mousePressed(e);
			else if (lvlCompleted)
				levelCompletedOverlay.mousePressed(e);
		}
		else {
			gameOverOverlay.mousePressed(e);
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		if (!gameOver) {
			if (paused)
				pauseOverlay.mouseReleased(e);
			else if (lvlCompleted)
				levelCompletedOverlay.mouseReleased(e);
		}
		else {
			gameOverOverlay.mouseReleased(e);
		}
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		if (!gameOver) {
			if (paused)
				pauseOverlay.mouseMoved(e);
			else if (lvlCompleted)
				levelCompletedOverlay.mouseMoved(e);
		}
		else {
			gameOverOverlay.mouseMoved(e);
		}
	}
	
	public void setMaxLvlOffsetX(int lvlOffset) {
		this.maxLvlOffsetX = lvlOffset;
	}

	public void setMaxLvlOffsetY(int lvlOffset) {
		this.maxLvlOffsetY = lvlOffset;
	}

	public void setLevelCompleted(boolean levelCompleted) {
		this.lvlCompleted = levelCompleted;
		if (lvlCompleted)
			game.getAudioPlayer().lvlCompleted();
	}
	
	public void unpauseGame() {
		paused = false;
	}
	
	public void windowFocusLost() {
		player.resetDirBooleans();
	}
	
	public Player getPlayer() {
		return player;
	}
	
	public EnemyManager getEnemyManager() {
		return enemyManager;
	}
	
	public ObjectManager getObjectManager() {
		return objectManager;
	}
	
	public LevelManager getLevelManager() {
		return levelManager;
	}
	
	public void setPlayerDying(boolean playerDying) {
		this.playerDying = playerDying;
	}
}
