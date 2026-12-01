package com.duncan.whosthatpokemon.control;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import com.csvreader.CsvReader;
import com.duncan.whosthatpokemon.data.Pokemon;

public class Util {

	public static int rollDice(int maxPip) {
		if (maxPip == 0) {
			return 0;
		}
		
		double randomVal = ThreadLocalRandom.current().nextDouble();
		System.out.println(randomVal + ", " + maxPip);
		return ((int) Math.round(randomVal * (maxPip - 1)));
	}

	public static List<Pokemon> loadPokemonList() {
		String pokemonFilename = "/pokemon.csv";
		List<Pokemon> pokemonList = new ArrayList<Pokemon>();

		InputStream pokemonFileInputStream = Util.class.getResourceAsStream(pokemonFilename);

		CsvReader csvReader = new CsvReader(new InputStreamReader(pokemonFileInputStream));

		try {
			csvReader.readHeaders();
			String[] headers = csvReader.getHeaders();
			System.out.println("headers=[" + headers[0] + "], headers[0].len=[" + headers[0].length() + "]");

			while (csvReader.readRecord()) {
				Pokemon pokemon = new Pokemon();

				String sequence = csvReader.get("sequence");
				String name = csvReader.get("name");
				String type1 = csvReader.get("type1");
				String type2 = csvReader.get("type2");
				String classification = csvReader.get("classification");
				String habitat = csvReader.get("habitat");
				String evolvesTo = csvReader.get("evolvesTo");
				String eggGroup1 = csvReader.get("eggGroup1");
				String eggGroup2 = csvReader.get("eggGroup2");
				String pokedexColor = csvReader.get("pokedexColor");

				pokemon.setSequence(Integer.valueOf(sequence).intValue());
				pokemon.setName(name);
				pokemon.setType1(type1);
				pokemon.setType2(type2);
				pokemon.setClassification(classification);
				pokemon.setHabitat(habitat);
				pokemon.setEvolvesTo(evolvesTo);
				pokemon.setEggGroup1(eggGroup1);
				pokemon.setEggGroup2(eggGroup2);
				pokemon.setPokedexColor(pokedexColor);

				pokemonList.add(pokemon);
			}
		} catch (IOException ioe) {
			System.out.println("error loading pokemon.csv: " + ioe.getMessage());
		}

		csvReader.close();

		System.out.println("pokemonList.size()=" + pokemonList.size() + "]");

		return pokemonList;
	}
}
