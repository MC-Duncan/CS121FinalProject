package com.duncan.whosthatpokemon.control;

import java.util.ArrayList;
import java.util.List;

import com.duncan.whosthatpokemon.data.Player;
import com.duncan.whosthatpokemon.data.Pokemon;
import com.duncan.whosthatpokemon.ui.Menu;
import com.duncan.whosthatpokemon.util.Dice;

public class Game {
	private List<Pokemon> pokemonList = null;
	private Player player = new Player();

	private Menu menu = new Menu();

	public Game() {
		super();
	}

	public void exec() {
		boolean playing = true;
		
		this.loadPokemonList();

		this.menu.displayWelcomeMenu();

		this.initPlayer();
		String startGame = this.menu.displayWelcomePlayerMenu(this.player.getName());

		if ("Y".equalsIgnoreCase(startGame)) {
			while (playing) {
				Pokemon pokemon = this.getSessionPokemon();
				
//				initSession(pokemon);
//				
//				playSession();
//				
//				tearDownSession();
			}
		} else {
			System.out.println("Exiting...");
			System.exit(0);
		}

	}

	protected void loadPokemonList() {
		this.pokemonList = new ArrayList<Pokemon>();

	}

	protected void initPlayer() {
		if (player.getName() == null) {
			String playerName = menu.displayNoPlayerMenu();
			player.setName(playerName);

			// System.out.println("player.name=[" + player.getName() + "]");
		}
	}

	protected Pokemon getSessionPokemon() {
		int pokemonIndex = Dice.rollDice(this.pokemonList.size());

		Pokemon pokemon =  this.pokemonList.get(pokemonIndex);
		this.pokemonList.remove(pokemonIndex);
		
		return pokemon;
	}
}
