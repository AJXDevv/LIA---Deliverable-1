# Pseudocode

## Game

- Constructor: Save the title and character names. Set the rating to 0.
- getGenre: Return the genre.
- setGenre: Save the new genre.
- getAgeRating: Return the age rating.
- setAgeRating: Save the new age rating.
- getTitle: Return the title.
- getCharacterNames: Return the character names.
- getRating: Return the rating.
- setTitle: Save the new title.
- setCharacterNames: Save the new character names.
- setRating: Save the new rating.
- rate: Save the given rating.
- startSession: Print a message saying the game is starting.
- displayInfo: Print the title, character names and rating.
- toString: Return the title, character names and rating as text.
- equals: If the other object is not a Game, return false. Otherwise, compare the titles and return the result.
- hashCode: Return the hash code of the title.

## GameLibrary

- Constructor: Create an empty list of games.
- getGames: Return the list of games.
- setGames: Replace the list with the given list.
- addGame: Add the given game to the list.
- listGames: Go through each game and print it.

### showTopRated

    IF the list is empty
        Stop
    Set best to the first game
    FOR each game in the list
        IF its rating is higher than best's rating
            Set best to this game
    Print best

### searchByGenre

    FOR each game in the list
        IF its genre matches the given genre
            Print the game

- toString: Return the game list as text.
- equals: If the other object is not a GameLibrary, return false. Otherwise, compare the two game lists and return the result.
- hashCode: Return the hash code of the game list.

## SinglePlayerGame

- Constructor: Call the Game constructor. Save the story name and story mode.
- getStoryName: Return the story name.
- setStoryName: Save the new story name.
- getStoryMode: Return whether story mode is enabled.
- setStoryMode: Save the new story mode value.
- playStory: If story mode is enabled, print the story name.
- toString: Return the Game information with the story name added.

## MultiplayerGame

- Constructor: Call the Game constructor. Save the maximum number of players and online status.
- getMaxPlayers: Return the maximum number of players.
- setMaxPlayers: Save the new maximum number of players.
- getIsOnline: Return the online status.
- setIsOnline: Save the new online status.
- joinGame: Print a message saying the player is joining the game.
- toString: Return the Game information with the maximum number of players added.

## Genre

Allow four genre values: ACTION, ADVENTURE, SPORTS and RACING.

## AgeRating

Allow three age ratings: AGE_18_PLUS, AGE_15_PLUS and AGE_10_PLUS.

## GameTest

### testConstructor

    Create a game called Minecraft with Steve as the character
    Check that the title is Minecraft
    Check that the rating is 0

### testRate

    Create a game
    Rate the game 5
    Check that the rating is 5

## GameLibraryTest

### testConstructor

    Create a game library
    Check that the list contains 0 games

### testAddGame

    Create a game library
    Create a game
    Add the game to the library
    Check that the list contains 1 game
    Check that the first game equals the game that was added

## Main

### main

    Create a Scanner
    Create a game library
    Create five sample games
    Set their genres, age ratings and ratings
    Add the five games to the library
    Set choice to -1

    WHILE choice is not 0
        Print the menu
        Ask the user for a choice
        IF the input is not a whole number
            Clear the input and go back to the menu

        SWITCH choice
            CASE 1
                List all games
            CASE 2
                Print the available genres
                Ask for a genre
                Search for games matching the genre, ignoring capitalization
            CASE 3
                Show the highest-rated game
            CASE 4, 5 or 6
                Print the numbered list of games
                Ask for a game number
                IF the input is not a whole number
                    Clear the input and go back to the menu
                IF the game number is out of range
                    Print an error and go back to the menu
                Get the selected game
                IF choice is 4
                    Display the game information
                ELSE IF choice is 5
                    Ask for a rating
                    IF the rating is a number between 0 and 5
                        Rate the game
                ELSE
                    Start the game
            CASE 7
                Ask for the title and character names
                Create a new game and add it to the library
            CASE 0
                Print Goodbye
            DEFAULT
                Print Invalid choice

    Close the Scanner
