package com.duncan.whosthatpokemon.data;

public class Pokemon {
	private int sequence;
	private String name;
	private String type1;
	private String type2;
	private String classification;
	private String habitat;
	private String evolvesTo;
	private String eggGroup1;
	private String eggGroup2;
	private String pokedexColor;

	public String getValue(String attribute) {
		String value = null;

		switch (attribute) {
		case "type1":
			value = this.getType1();
			break;

		case "type2":
			value = this.getType2();
			break;

		case "classification":
			value = this.getClassification();
			break;

		case "habitat":
			value = this.getHabitat();
			break;

		case "evolvesTo":
			value = this.getEvolvesTo();
			break;

		case "eggGroup1":
			value = this.getEggGroup1();
			break;

		case "eggGroup2":
			value = this.getEggGroup2();
			break;

		case "pokedexColor":
			value = this.getPokedexColor();
			break;
		}

		return value;
	}

	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getType1() {
		return type1;
	}

	public void setType1(String type1) {
		this.type1 = type1;
	}

	public String getType2() {
		return type2;
	}

	public void setType2(String type2) {
		this.type2 = type2;
	}

	public String getClassification() {
		return classification;
	}

	public void setClassification(String classification) {
		this.classification = classification;
	}

	public String getHabitat() {
		return habitat;
	}

	public void setHabitat(String habitat) {
		this.habitat = habitat;
	}

	public String getEvolvesTo() {
		return evolvesTo;
	}

	public void setEvolvesTo(String evolvesTo) {
		this.evolvesTo = evolvesTo;
	}

	public String getEggGroup1() {
		return eggGroup1;
	}

	public void setEggGroup1(String eggGroup1) {
		this.eggGroup1 = eggGroup1;
	}

	public String getEggGroup2() {
		return eggGroup2;
	}

	public void setEggGroup2(String eggGroup2) {
		this.eggGroup2 = eggGroup2;
	}

	public String getPokedexColor() {
		return pokedexColor;
	}

	public void setPokedexColor(String pokedexColor) {
		this.pokedexColor = pokedexColor;
	}
}
