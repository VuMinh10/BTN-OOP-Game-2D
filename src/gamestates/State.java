package gamestates;

import java.awt.event.MouseEvent;

import audio.AudioPlayer;
import main.Game;
import ui.MenuButton;

public class State {
	protected Game game;

	public State(Game game) {
		this.game = game;
	}

	public Game getGame() {
		return game;
	}
	public boolean isIn(MouseEvent e, MenuButton mb) {
		return mb.getBounds().contains(e.getX(), e.getY());
	}
	public void setGamestate(Gamestate state) {
		switch(state) {
		case MENU -> game.getAudioPlayer().playSong(0);
		case PLAYING -> game.getAudioPlayer().playSong(0);
		}
		
		Gamestate.state = state;
	}
}
 