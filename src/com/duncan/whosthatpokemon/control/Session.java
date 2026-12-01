package com.duncan.whosthatpokemon.control;

import java.util.ArrayList;
import java.util.List;

import com.duncan.whosthatpokemon.data.Player;
import com.duncan.whosthatpokemon.data.Pokemon;
import com.duncan.whosthatpokemon.ui.Menu;

public class Session {
	private Player player;
	private Pokemon pokemon;

	private Menu menu = new Menu();

	List<String> attrList = new ArrayList<String>();

	public Session(Player player, Pokemon pokemon) {
		super();
		this.player = player;
		this.pokemon = pokemon;
	}

	public void initSession() {
		this.attrList.add("type1");
		this.attrList.add("type2");
		this.attrList.add("classification");
		this.attrList.add("habitat");
		this.attrList.add("evolvesTo");
		this.attrList.add("eggGroup1");
		this.attrList.add("eggGroup2");
		this.attrList.add("pokedexColor");
	}

	public void playSession() {
		boolean playing = true;

		this.menu.displaySessionMenu();
		while (playing) {
			String roundAttr = this.getRoundAttr();

			if (roundAttr == null || roundAttr.isBlank()) {
				this.menu.displayYouLoseMenu(player.getName(), pokemon.getName());
				break;
			}

			String roundResponse = this.menu.displayRoundMenu(roundAttr, this.pokemon.getValue(roundAttr));

			if (this.pokemon.getName().equalsIgnoreCase(roundResponse)) {
				this.menu.displayYouWonMenu(player.getName());
				break;
			} else {
				this.menu.displayWrongAnswerMenu();
			}
		}
	}

	protected String getRoundAttr() {
		String roundAttr = null;
		do {
			roundAttr = getRoundAttrBasic();
		} while (this.attrList.size() > 0
				&& (this.pokemon.getValue(roundAttr) == null || this.pokemon.getValue(roundAttr).isBlank()));

		return roundAttr;
	}

	protected String getRoundAttrBasic() {
		String roundAttr = null;
		
		if (this.attrList.size() > 0) {
			int attrIndex;
			if (this.attrList.size() != 1) {
				attrIndex = Util.rollDice(this.attrList.size());
			} else {
				attrIndex = 0;
			}
			roundAttr = this.attrList.get(attrIndex);
			this.attrList.remove(attrIndex);
		}

		return roundAttr;
	}
}
