package utils;

import static utils.Constants.PlayerConstants.GetSpriteAmount;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import entities.Red_werewolf;
import static utils.Constants.EnemyConstants.RED_WEREWOLF;
import static utils.Constants.EnemyConstants.RED_WEREWOLF_HEIGHT_DEFAULT;
import static utils.Constants.EnemyConstants.RED_WEREWOLF_WIDTH_DEFAULT;

import main.Game;

public class LoadSave {
	
	public static final String[] LEVELIMGS = {"/levelimg/level_0.png", "/levelimg/level_1.png", "/levelimg/level_2.png"};
	public static final String LEVEL_0_DATA = "/levels/level_0_data.png";
	public static final String MENU_BUTTONS = "/button_atlas.png";
	public static final String MENU_BACKGROUND = "/menu_background.png";
	public static final String PAUSE_BACKGROUND = "/pause_menu.png";
	public static final String SOUND_BUTTONS = "/sound_button.png";
	public static final String URM_BUTTONS = "/urm_buttons.png";
	public static final String VOLUME_BUTTONS = "/volume_buttons.png";
	public static final String MENU_BACKGROUND_IMG = "/background_menu.png";
	public static final String RED_WEREWOLF_SPRITE = "/red_werewolf_atlas.png";
	public static final String MINOTAUR_SPRITE = "/minotaur_sprite.png";
	public static final String FROSTY_SPRITE = "/frost_guardian_sprite.png";
	public static final String FROST_GUARDIAN_SPRITE = "/frost_guardian_sprite.png";
	public static final String GOLEM_SPRITE = "/golem_sprite.png";
	public static final String SPROUT_SPRITE = "/sprout_sprite.png";
	public static final String CULTIST_SPRITE = "/cultist_sprite.png";
	public static final String HEALTH_BAR = "/healthbar.png";
	public static final String HEALTH_POINTS = "/healthpoints.png";
	public static final String STAMINA_BAR = "/staminabar.png";
	public static final String STAMINA = "/stamina.png";
	public static final String XPBAR = "/xpbar.png";
	public static final String XP = "/xp.png";
	
	public static final String ENEMY_HEALTH_BAR = "/enemyHPBar.png";
	public static final String ENEMY_HEALTH_POINTS = "/enemyHP.png";
	public static final String HPBG = "/hpbarbg.png";
	public static final String HPICON = "/hpicon.png";
	public static final String COMPLETED_IMG = "/completed_sprite.png";
	public static final String POTION_ATLAS = "/potions_sprites.png";
	public static final String CONTAINER_ATLAS = "/objects_sprites.png";
	public static final String[] aniType = {"idle", "run", "attack1", "jump", "falling", "dead"};
	public static final String DEATH_SCREEN = "/deadoverlay.png";
	public static final String OPTIONS_MENU = "/options_background.png";
	public static final String MARK = "/24.png";
	
	public static BufferedImage[][] GetPlayerAtlas() {
		BufferedImage[][] img = new BufferedImage[aniType.length][10];
		for (int i = 0; i < aniType.length; i++) {
			for (int j = 0; j < GetSpriteAmount(i); j++) {
				String dir = "/wk" + aniType[i] + "/" + aniType[i] + j + ".png";
				InputStream is = LoadSave.class.getResourceAsStream(dir);
				try {
					img[i][j] = ImageIO.read(is);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} finally {
					try {
						is.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		return img;
	}
	
	public static BufferedImage GetSpriteAtlas(String dir) {
		BufferedImage img = null;
		InputStream is = LoadSave.class.getResourceAsStream(dir);
		try {
			img = ImageIO.read(is);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				is.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return img;
	}
	
	public static BufferedImage[] GetAllLevels() {
		URL url = LoadSave.class.getResource("/leveldata");
		File file = null;

		try {
			file = new File(url.toURI());
		} catch (URISyntaxException e) {
			e.printStackTrace();
		}

		File[] files = file.listFiles();
		File[] filesSorted = new File[files.length];

		for (int i = 0; i < filesSorted.length; i++)
			for (int j = 0; j < files.length; j++) {
				if (files[j].getName().equals((i) + ".png"))
					filesSorted[i] = files[j];

			}

		BufferedImage[] imgs = new BufferedImage[filesSorted.length];

		for (int i = 0; i < imgs.length; i++)
			try {
				imgs[i] = ImageIO.read(filesSorted[i]);
			} catch (IOException e) {
				e.printStackTrace();
			}

		return imgs;
	}
	
	public static BufferedImage[][] LoadSingleEnemyImgs(String dir, BufferedImage[][] enemyArr, int width, int height){
		BufferedImage temp = LoadSave.GetSpriteAtlas(dir);
		for (int i = 0; i < enemyArr.length; i++) {
			for (int j = 0; j < enemyArr[i].length; j++) {
				enemyArr[i][j]= temp.getSubimage(j * width, i * height, width, height);
			}
		}
		return enemyArr;
	}
}
