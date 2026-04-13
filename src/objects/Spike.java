package objects;

import main.Game;

public class Spike extends GameObject{

	public Spike(int x, int y, int objType) {
		super(x, y, objType);
		
		initHitbox(40, 40);
		xDrawOffset = 0;
		yDrawOffset = 0;
	}

}