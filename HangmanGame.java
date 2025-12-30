// Khau, Andy 2037941
public class HangmanGame{
  final static java.util.Scanner scan = new java.util.Scanner(System.in);
  public static void main(String[] args){
    
    runGame(); 
    
  }
  
  //Word dsInput to guess
  public static char[]toCharArray(String WordGuess)
  {
    char[] word = new char[WordGuess.length()];
    
    for (int i = 0; i < word.length; i++)
    {
      word[i] = toUpperCase(WordGuess.charAt(i));
    }
    return word;
  }  
  
  //Change all lower case to upper Case
  public static char toUpperCase(char c)
  {
    c = Character.toUpperCase(c);
    return c;
  }
  
  //Check the letter that is in the Word
  public static boolean isLetterInWord(char[] WordGuess, char c)
  {
    boolean isLetterInWord = false;
    
    for(int i = 0; i < WordGuess.length; i++)
    {
      if (WordGuess[i] == c)
      {
        isLetterInWord = true;
        break;
      }
    }
    return isLetterInWord;
  }
  
  //Print the guess letters
  public static void printGuesses(boolean[] guesses)
  {
    System.out.print("Guessed Letters Are: ");
    //ascii table 
    int ascii = 65;
    
    for (int i = 0; i < 26; i++)
    {
      if (guesses[i])
      {
        System.out.print((char)ascii + " ");
      }
      ascii = ascii + 1;
    }
    System.out.println(""); 
    
  }
  
  //Print the guess letters in the word that you must guess
  public static void printWord(char[] word, boolean[] guesses)
  {
    for (int i = 0; i < word.length; i++)
    {
      if (guesses[word[i]-65])
      {
        System.out.print(word[i]+ " ");
      }
      else  
      {
        System.out.print("_ ");     
      }
    }
    System.out.println("");
    
  }
  
  //What happen when you finish the game or loose the game
  public static boolean isGameOver(char[] word, boolean[] guesses, int misses)
  {
    boolean isGameOver = false;
    //when you fail to guess 6 letter
    if (misses == 6)
    {
      isGameOver = true;
    }
    else 
    {
      for (int i = 0; i < word.length; i++)
      {
        if (!guesses[word[i]-65])
        { 
          isGameOver = false;
          break;
        }
        else
        {
          isGameOver = true;
        }
      }
    }
    return isGameOver;
  }
  
  //Print all the answers and instructions
  public static void runGame()
  {
    System.out.println("Enter word for player two to guess");
    String WordGuess = scan.next();
    
    boolean[] guesses = new boolean[26];
    char[] word = new char[WordGuess.length()];
    int misses = 0;
    
    word = toCharArray(WordGuess);  
    boolean isGameOver = isGameOver(word, guesses, misses); 
    
    printGuesses(guesses);
    printWord(word, guesses);
    printHangman(misses);
    
    //The guessing game
    while (!isGameOver)
    {
      System.out.println("Enter a letter to Guess");
      char c = scan.next().charAt(0);    
      c = toUpperCase(c);
      guesses[c-65] = true;
      
      boolean isLetterInWord = isLetterInWord(word, c);
      
      if (!isLetterInWord)
      {
        misses++;
      }
      
      System.out.println("Number of Mistake : " + misses ); 
      
      printGuesses(guesses);
      printWord(word, guesses);
      printHangman(misses);
      isGameOver = isGameOver(word, guesses, misses); 
    }
    
    if ( misses == 6 )
    {
      System.out.println("You Lost");
    }
    else
    {
      System.out.println("You Won");
    }
  }
  
//printHanging takes as input the number of misses the player has made,
//and prints out the hangman corresponding to the number of misses they have made
//printHanging does not return any values
  public static void printHangman(int misses){
    //Initially, no part of the hangman should be drawn, leave blank spaces for each
    String head = " ", body = " ", larm = " ", rarm = " ", lleg = " ", rleg = " ";
    switch (misses){
      default: rleg = "\\"; //After making 6 or more misses, we add on the head - the player has lost
      case 5: lleg = "/"; //After making 5 or more misses, we draw the right leg
      case 4: rarm = "\\";  //After making 4 or more misses, we draw the left leg
      case 3: larm = "/"; //After making 3 or more misses, we draw the right arm
      case 2: body = "|";  //After making 2 or more misses, we draw the left arm
      case 1: head = "0";  //After making 1 or more misses, we draw the left arm
      case 0: ;            //With 0 misses, nothing should be drawn
    }    
    //Print statement which draws the hangman
    System.out.println("___________\n" +
                       "|         |\n" +
                       "|         " + head +"\n" +
                       "|        " + larm + body + rarm + "\n" +
                       "|       " + larm + " " + body + " " + rarm + "\n" +
                       "|        " + lleg + " " + rleg + "\n" +
                       "|       " + lleg + "   " + rleg + "\n" +
                       "|__________\n");
  } 
}