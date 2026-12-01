package com.duncan.whosthatpokemon.ui;

import java.util.Scanner;

public class Menu {
	public static String LS = System.lineSeparator();

	private Scanner scanner = new Scanner(System.in);

	public static void clearScreen() {
		System.out.print("\033[H\033[2J");
		System.out.flush();
	}

	protected String getInput() {
		return scanner.nextLine();
	}

	public void displayWelcomeMenu() {
		StringBuffer sb = new StringBuffer();

		sb.append(">>>>> Welcome to 'Who's that Pokemon?'! <<<<<" + LS);
		sb.append(LS);
		sb.append("This game will test your knowledge of Gen1 Pokemon.  " + LS);
		sb.append("For a given Gen1 Pokemon, I will provide attributes that describe that Pokemon.  " + LS);
		sb.append("Your objective is to guess the Pokemon in as few guesses as possible." + LS);
		sb.append(LS);

		System.out.println(sb.toString());
	}

	public String displayNoPlayerMenu() {
		StringBuffer sb = new StringBuffer();

		sb.append("Before we begin, I need to know who you are" + LS);
		sb.append(LS);
		sb.append("Please type your name:  ");

		System.out.print(sb.toString());

		String response = null;
		response = this.getInput();

		System.out.println(LS);

		return response;
	}

	public String displayWelcomePlayerMenu(String playerName) {
		StringBuffer sb = new StringBuffer();

		sb.append("Welcome, " + playerName + ", to 'Who's that Pokemon?'" + LS);
		sb.append(LS);
		sb.append("Would you like to play a game? (Y/N):  ");

		System.out.print(sb.toString());

		String response = null;
		response = this.getInput();

		System.out.println(LS);

		return response;
	}

	public void displaySessionMenu() {

		StringBuffer sb = new StringBuffer();

		sb.append("I am thinking of a Pokemon, and I want you to guess it!" + LS);

		System.out.println(sb.toString());

	}

	public String displayRoundMenu(String attr, String value) {
		StringBuffer sb = new StringBuffer();

		sb.append("Here's a clue for you!" + LS);
		sb.append(LS);
		sb.append("The attribute, " + attr + ", has a value of [" + value + "]" + LS);
		sb.append(LS);
		sb.append("Who's that Pokemon?! (Type the Pokemon's name):  ");

		System.out.print(sb.toString());

		String response = null;
		response = this.getInput();

		System.out.println(LS);

		return response;
	}

	public String displayPlayAgainMenu() {
		StringBuffer sb = new StringBuffer();

		sb.append("Would you like to play again? (Y/N): ");

		System.out.print(sb.toString());

		String response = null;
		response = this.getInput();

		return response;
	}

	public void displayThanksForPlaying() {
		StringBuffer sb = new StringBuffer();

		sb.append("Thank you for playing Who's That Pokemon?!" + LS);
		sb.append("I hope you play again soon!");

		System.out.println(sb.toString());
	}

	public void displayYouWonMenu(String playerName) {
		StringBuffer sb = new StringBuffer();

		sb.append("Congratulations, " + playerName + ", you guessed the right Pokemon and won!" + LS);
		sb.append("You are offically a Pokemon Master! But can you guess the others?" + LS);

		System.out.println(sb.toString());
	}

	public void displayWrongAnswerMenu() {
		System.out.println("I'm sorry, but that is not the right Pokemon." + LS);
	}

	public void displayYouLoseMenu(String playerName, String pokemonName) {
		StringBuffer sb = new StringBuffer();

		sb.append("I'm sorry, " + playerName + ", but you failed to guess the correct Pokemon" + LS);
		sb.append("The correct Pokemon was " + pokemonName + LS);
		sb.append("Try again and see if you can get it right!" + LS);

		System.out.println(sb.toString());
	}

}
