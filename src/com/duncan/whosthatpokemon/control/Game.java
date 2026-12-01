package com.duncan.whosthatpokemon.control;

import java.util.List;

import com.duncan.whosthatpokemon.data.Player;
import com.duncan.whosthatpokemon.data.Pokemon;
import com.duncan.whosthatpokemon.ui.Menu;

public class Game {
	private List<Pokemon> pokemonList = null;
	private Player player = new Player();

	private Menu menu = new Menu();

	public Game() {
		super();
	}

	public void exec() {
		boolean playing = true;

		this.pokemonList = Util.loadPokemonList();

		this.menu.displayWelcomeMenu();

		this.initPlayer();
		String startGame = this.menu.displayWelcomePlayerMenu(this.player.getName());

		if ("Y".equalsIgnoreCase(startGame)) {
			while (playing) {
				Pokemon pokemon = this.getSessionPokemon();

				Session session = new Session(player, pokemon);

				session.initSession();
				session.playSession();

				String playAgainResponse = this.menu.displayPlayAgainMenu();
				if (!"Y".equalsIgnoreCase(playAgainResponse)) {
					playing = false;
				}
			}
		} else {
			System.out.println("Exiting...");
			System.exit(0);
		}

		this.menu.displayThanksForPlaying();
	}

	protected void initPlayer() {
		if (player.getName() == null) {
			String playerName = menu.displayNoPlayerMenu();
			player.setName(playerName);

			// System.out.println("player.name=[" + player.getName() + "]");
		}
	}

	protected Pokemon getSessionPokemon() {
		Pokemon pokemon = null;

		if (this.pokemonList.size() > 0) {
			int pokemonIndex;
			if (this.pokemonList.size() != 1) {
				pokemonIndex = Util.rollDice(this.pokemonList.size());
			} else {
				pokemonIndex = 0;
			}
			pokemon = this.pokemonList.get(pokemonIndex);
			this.pokemonList.remove(pokemonIndex);
		}

		return pokemon;
	}
}
