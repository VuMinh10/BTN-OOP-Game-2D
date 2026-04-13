package utils;

import main.Game;

public class Constants {
	
	public static final float GRAVITY = 0.04f * Game.SCALE;
	
	public static class ObjectConstants {

		public static final int RED_POTION = 1;
		public static final int BLUE_POTION = 2;
		public static final int BARREL = 3;
		public static final int BOX = 4;
		public static final int SPIKE = 10;

		public static final int RED_POTION_VALUE = 15;
		public static final int BLUE_POTION_VALUE = 10;

		public static final int CONTAINER_WIDTH_DEFAULT = 64;
		public static final int CONTAINER_HEIGHT_DEFAULT = 48;
		public static final int CONTAINER_WIDTH = (int) (Game.SCALE * CONTAINER_WIDTH_DEFAULT);
		public static final int CONTAINER_HEIGHT = (int) (Game.SCALE * CONTAINER_HEIGHT_DEFAULT);

		public static final int POTION_WIDTH_DEFAULT = 12;
		public static final int POTION_HEIGHT_DEFAULT = 16;
		public static final int POTION_WIDTH = (int) (Game.SCALE * POTION_WIDTH_DEFAULT * 2);
		public static final int POTION_HEIGHT = (int) (Game.SCALE * POTION_HEIGHT_DEFAULT * 2);

		public static int GetSpriteAmount(int object_type) {
			switch (object_type) {
			case RED_POTION, BLUE_POTION:
				return 7;
			case BARREL, BOX:
				return 8;
			}
			return 1;
		}
	}

	
	public static class EnemyConstants {
		public static final int RED_WEREWOLF = 1;
		public static final int MINOTAUR = 2;
		public static final int GOLEM = 3;
		public static final int FROSTY = 4;
		public static final int SPROUT = 5;
		public static final int CULTIST = 6;
		
		public static final int IDLE = 0;
		public static final int RUNNING = 1;
		public static final int ATTACK = 6;
		public static final int HIT = 8;
		public static final int DEAD = 9;
		
		public static final int ATTACKF = 2;
		public static final int HITF = 3;
		public static final int DEADF = 4;
		
		public static final int RED_WEREWOLF_WIDTH_DEFAULT = 128;
		public static final int RED_WEREWOLF_HEIGHT_DEFAULT = 128;
		
		public static final int RED_WEREWOLF_WIDTH = (int)(RED_WEREWOLF_WIDTH_DEFAULT * Game.SCALE);
		public static final int RED_WEREWOLF_HEIGHT = (int)(RED_WEREWOLF_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int RED_WEREWOLF_DRAWOFFSET_X = (int)(37 * Game.SCALE);
		public static final int RED_WEREWOLF_DRAWOFFSET_Y = (int)(51 * Game.SCALE);
		
		public static final int MINOTAUR_WIDTH_DEFAULT = 96;
		public static final int MINOTAUR_HEIGHT_DEFAULT = 96;
		
		public static final int MINOTAUR_WIDTH = (int)(3 * MINOTAUR_WIDTH_DEFAULT * Game.SCALE);
		public static final int MINOTAUR_HEIGHT = (int)(3 * MINOTAUR_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int MINOTAUR_DRAWOFFSET_X = (int)(96 * Game.SCALE);
		public static final int MINOTAUR_DRAWOFFSET_Y = (int)(75 * Game.SCALE);
		
		public static final int FROSTY_WIDTH_DEFAULT = 192;
		public static final int FROSTY_HEIGHT_DEFAULT = 128;
		
		public static final int FROSTY_WIDTH = (int)(2*FROSTY_WIDTH_DEFAULT * Game.SCALE);
		public static final int FROSTY_HEIGHT = (int)(2*FROSTY_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int FROSTY_DRAWOFFSET_X = (int)(2*56 * Game.SCALE);
		public static final int FROSTY_DRAWOFFSET_Y = (int)(2*34 * Game.SCALE);
		
		public static final int GOLEM_WIDTH_DEFAULT = 90;
		public static final int GOLEM_HEIGHT_DEFAULT = 64;
		
		public static final int GOLEM_WIDTH = (int)(2*GOLEM_WIDTH_DEFAULT * Game.SCALE);
		public static final int GOLEM_HEIGHT = (int)(2*GOLEM_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int GOLEM_DRAWOFFSET_X = (int)(60 * Game.SCALE);
		public static final int GOLEM_DRAWOFFSET_Y = (int)(63 * Game.SCALE);
		
		public static final int SPROUT_WIDTH_DEFAULT = 96;
		public static final int SPROUT_HEIGHT_DEFAULT = 96;
		
		public static final int SPROUT_WIDTH = (int)(SPROUT_WIDTH_DEFAULT * Game.SCALE);
		public static final int SPROUT_HEIGHT = (int)(SPROUT_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int SPROUT_DRAWOFFSET_X = (int)(24 * Game.SCALE);
		public static final int SPROUT_DRAWOFFSET_Y = (int)(18 * Game.SCALE);
		
		public static final int CULTIST_WIDTH_DEFAULT = 200;
		public static final int CULTIST_HEIGHT_DEFAULT = 200;
		
		public static final int CULTIST_WIDTH = (int)(CULTIST_WIDTH_DEFAULT * Game.SCALE);
		public static final int CULTIST_HEIGHT = (int)(CULTIST_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int CULTIST_DRAWOFFSET_X = (int)(55 * Game.SCALE);
		public static final int CULTIST_DRAWOFFSET_Y = (int)(30 * Game.SCALE);
		
		public static int GetSpriteAmount(int enemy_type, int enemy_state) {
			switch(enemy_type) {
			case RED_WEREWOLF:
				switch(enemy_state) {
				case IDLE:
					return 8;
				case RUNNING:
					return 9;
				case ATTACK:
					return 4;
				case HIT:
					return 2;
				case DEAD:
					return 2;
				default:
					return 0;
				}
				
			case MINOTAUR:
				switch(enemy_state) {
				case IDLE:
					return 4;
				case RUNNING:
					return 7;
				case ATTACK:
					return 8;
				case HIT:
					return 2;
				case DEAD:
					return 5;
				default:
					return 0;
				}
			case FROSTY:
				switch(enemy_state) {
				case IDLE:
					return 6;
				case RUNNING:
					return 10;
				case ATTACKF:
					return 14;
				case HITF:
					return 7;
				case DEADF:
					return 16;
				default:
					return 0;
				}
			case GOLEM:
				switch(enemy_state) {
				case IDLE:
					return 8;
				case RUNNING:
					return 10;
				case ATTACKF:
					return 11;
				case HITF:
					return 4;
				case DEADF:
					return 12;
				default:
					return 0;
				}
			case SPROUT:
				switch(enemy_state) {
				case IDLE:
					return 4;
				case RUNNING:
					return 5;
				case ATTACKF:
					return 6;
				case HITF:
					return 5;
				case DEADF:
					return 8;
				default:
					return 0;
				}
			case CULTIST:
				switch(enemy_state) {
				case IDLE:
					return 5;
				case RUNNING:
					return 6;
				case ATTACKF:
					return 5;
				case HITF:
					return 4;
				case DEADF:
					return 6;
				default:
					return 0;
				}
			}
			
			return 0;
		}
		
		public static int GetMaxHealth(int enemyType) {
			switch(enemyType) {
			case RED_WEREWOLF:
				return 45;
			case MINOTAUR:
				return 110;
			case FROSTY:
				return 80;
			case GOLEM:
				return 30;
			case SPROUT:
				return 60;
			case CULTIST:
				return 150;
			default:
				return 1;
			}
		}
		
		public static int GetEnemyDmg(int enemyType) {
			switch(enemyType) {
			case RED_WEREWOLF:
				return 20;
			case MINOTAUR:
				return 40;
			case FROSTY:
				return 30;
			case GOLEM:
				return 15;
			case SPROUT:
				return 30;
			case CULTIST:
				return 55;
			default:
				return 1;
			}
		}
		
		public static int GetEnemyXP(int enemyType) {
			switch(enemyType) {
			case RED_WEREWOLF:
				return 60;
			case MINOTAUR:
				return 140;
			case FROSTY:
				return 100;
			case GOLEM:
				return 40;
			case SPROUT:
				return 80;
			case CULTIST:
				return 180;
			default:
				return 1;
			}
		}
	}
	
	public static class UI {
		public static class Buttons {
			public static final int B_WIDTH_DEFAULT = 140;
			public static final int B_HEIGHT_DEFAULT = 56;
			public static final int B_WIDTH = (int) (B_WIDTH_DEFAULT * Game.SCALE);
			public static final int B_HEIGHT = (int) (B_HEIGHT_DEFAULT * Game.SCALE);
		}
		public static class PauseButtons{
			public static final int SOUND_SIZE_DEFAULT = 42;
			public static final int SOUND_SIZE = (int) (SOUND_SIZE_DEFAULT * Game.SCALE);
		}
		
		public static class URMButtons {
			public static final int URM_DEFAULT_SIZE = 56;
			public static final int URM_SIZE = (int)(URM_DEFAULT_SIZE * Game.SCALE);
		}
		
		public static class VolumeButtons{
			public static final int VOLUME_DEFAULT_WIDTH = 28;
			public static final int VOLUME_DEFAULT_HEIGHT = 44;
			public static final int SLIDER_DEFAULT_WIDTH = 215;
			
			public static final int VOLUME_WIDTH = (int)(VOLUME_DEFAULT_WIDTH * Game.SCALE);
			public static final int VOLUME_HEIGHT = (int)(VOLUME_DEFAULT_HEIGHT * Game.SCALE);
			public static final int SLIDER_WIDTH = (int)(SLIDER_DEFAULT_WIDTH * Game.SCALE);
		}
	}
	public static class Directions {
		public static final int LEFT = 0;
		public static final int RIGHT = 1;
		public static final int UP = 2;
		public static final int DOWN = 3;
	}
	
	public static class PlayerConstants {
		public static final int IDLE = 0;
		public static final int RUNNING = 1;
		public static final int ATTACK1 = 2;
		public static final int JUMP = 3;
		public static final int FALLING = 4;
		public static final int DEAD = 5;
		
		public static int GetSpriteAmount(int player_action) {
			switch(player_action) {
			
			case IDLE:
				return 7;
			case RUNNING:
				return 6;
			case ATTACK1:
				return 3;
			case JUMP:
				return 6;
			case FALLING:
				return 1;
			case DEAD:
				return 8;
			default:
				return 1;
			}
		}
	}
}
