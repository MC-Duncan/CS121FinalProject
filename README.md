# CS121FinalProject

##UML Diagram

```mermaid

classDiagram

class Game {
    - create Player class
    - create Menu class

    + Game()
    + void exec()
    # void loadPokemonList()
    # initPlayer()
    # String getSessionPokemon()

}

class Session {
    + startRound()
    + initializePokemonQuestionList()
    + playRound()
}

class Player {
    - String name = null
    + Player()
    + String getName()
    + void setName(String name)
}

class Pokemon {
    - String name
    - String type1
    - String type2
    - String classification
    - String habitat
    - String evolvesTo
    - String eggGroup1
    - String eggGroup2
    - String pokedexColor

    + String getName()
    + void setName(String name)
    + String getType1()
    + void setType1(String type1)
    + String getType2()
    + void setType2(String type2)
    + String getClassification()
    + void setClassification(String classification)
    + String getHabitat()
    + void setHabitat(String habitat)
    + String getEvolvesTo()
    + void setEvolvesTo(String evolvesTo)
    + String getEggGroup1()
    + void setEggGroup1(String eggGroup1)
    + String getEggGroup2()
    + void setEggGroup2(String eggGroup2)
    + String getPokedexColor()
    + void setPokedexColor(String pokedexColor)
}

class Menu {
    + void displayWelcomeMenu()
    + String displayNoPlyerMenu()
    + String displayWelcomePlayerMenu(String playerName)
    + String displaySessionMenu()
    + String displayRoundMenu()
}

class Dice{
    + int rollDice(int maxPip)
}
```