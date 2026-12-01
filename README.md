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

class Menu
```
    public static void clearScreen()

    protected String getInput()

    public void displayWelcomeMenu()

    public String displayNoPlayerMenu()

    public String displayWelcomePlayerMenu(String playerName)

    public void displaySessionMenu()

    public String displayRoundMenu(String attr, String value)

    public String displayPlayAgainMenu()

    public void displayThanksForPlaying()

    public void displayYouWonMenu(String playerName)

    public void displayWrongAnswerMenu()

    public void displayYouLoseMenu(String playerName, String pokemonName)
```

class Player
```
    private String name

    public Player()

    public String getName()

    public void setName(String name)
```

class Pokemon
```
    private int sequence

    private String (all attributes)

    getters and setters for all attributes
```

class Util
```
    public static int rollDice(int maxPip)

    public static List<Pokemon> loadPokemonList():
        String pokemonFilename
        create new arraylist
        create an input stream
        create a csv reader

        try:
            get all data for each attribute type
            set it all to the equivalent String variable
    
    close csv reader

    return pokemonList
```

class Game
```
    public void exec():
        boolean playing
        load the pokemonList
        display welcome menu
        display the welcome player menu and get the name

        if the players starts the game:
            while playing is true:
                roll for the session pokemon
                start the session
                display play again menu
                if the player quits:
                    set playing to false
        
        else:
            exit the game and end the program
        
        display the thanks for playing menu

    protected void initPlayer():
        if there isn't a playername:
            display the no player menu and set the player name
    
    protect Pokemon getSessionPokemon():
        if the pokemon list size is greater than 0:
            int pokemonIndex
            if a pokemon hasn't been selected:
                roll the dice with a max number of the pokemon left
            else:
                set the pokemonIndex to 0
            
            remove the pokemon picked from the list

        return pokemon
```

class Session
```
    public Session(Player player, Pokemon pokemon):

    public void initSession():
        add all the attributes to the attribute list
    
    public void playSession():
        boolean playing
        
        display session menu
        while playing is true:
            get a round attribute
            
            if the attribute is null or is blank:
                display the you lose menu
                break
            
            display the round menu

            if the user guesses the right pokemon:
                display the you won menu
                break
            else:
                display the wrong answer menu
    
    protected String getRoundAttr():

    protected String getRoundAttrBasic():
        String roundAttr = null

        if the attribute list size is > 0:
            int attrIndex
            if the attribute list size is not = to 1
                set attrIndex to the result of rolling the dice
            else:
                set attrIndex to 0
            
            set roundAttr to the attrIndex
            remove the attrIndex from the list
        
        return roundAttr
```

class MainRunner
```
    public static void main(String[] args):
        run game.exec()
```