package com.duncan.whosthatpokemon.util;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {

	public static int rollDice(int maxPip) {
		double randomVal = ThreadLocalRandom.current().nextDouble();

		return ((int) Math.round(randomVal * maxPip)) - 1;
	}
}
