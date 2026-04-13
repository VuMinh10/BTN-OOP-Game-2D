package objects;

import static utils.Constants.ObjectConstants.*;

import main.Game;

public class GameContainer extends GameObject {

	public GameContainer(int x, int y, int objType) {
		super(x, y, objType);
		createHitbox();
	}

	private void createHitbox() {
		if (objType == BOX) {
			initHitbox(40, 29);

			xDrawOffset = (int) (11 * Game.SCALE);
			yDrawOffset = (int) (19 * Game.SCALE);
			hitbox.y += (int) (Game.SCALE * 11);

		} else {
			initHitbox(37, 40);
			xDrawOffset = (int) (13 * Game.SCALE);
			yDrawOffset = (int) (8 * Game.SCALE);
		}

//		hitbox.y += yDrawOffset + (int) (Game.SCALE * 0);
		hitbox.x += xDrawOffset / 2;
	}

	public void update() {
		if (doAnimation)
			updateAnimationTick();
	}
}