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

	public String displaySessionMenu() {
		String response = null;

		StringBuffer sb = new StringBuffer();

		sb.append("" + LS);

		System.out.println(sb.toString());
		
		return response;

	}

	public String displayRoundMenu() {
		String response = null;

		return response;
	}

}
