import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class NumberOfWords
{
	public static void main(String[] args) {
		//Our main string
		String phrase = "For God so loved the world that he sent his one and only son that whoever believes in him shall not perish but have eternal life";
        //Splits it into each word
        String[] splitPhrase = phrase.split(" +");
        //Places that split string into a list
        List<String> listOfWords = Arrays.asList(splitPhrase);
		
		//Sets up the class to track numbers
		List<WordInPhrase> wordObjects = new ArrayList<>();
        
        //A more efficient kind of for loop
        for (String word : listOfWords) {
            word = word.toLowerCase();
            boolean found = false;
            
            //Checks if it has been found and if it has, adds to its total
            for (WordInPhrase w : wordObjects) {
                if (w.word.equals(word)) {
                    w.numUsed++;
                    found = true;
                    break;
                }
            }
            
            //If it isn't found, adds it to the database
            if (!found) {
                wordObjects.add(new WordInPhrase(word, 1));
            }
        }
        
        //Prints out the word
		String targetWord = "the";
        int count = 0;
        
        for (WordInPhrase w : wordObjects) {
            if (w.word.equalsIgnoreCase(targetWord)) {
                count = w.numUsed;
                break;
            }
        }
        System.out.println();
        System.out.println("\"" + targetWord + "\" appears " + count + " time(s).");
		System.out.println();
	}
}



//The class that keeps track of the words and how many times they have occurred. 
class WordInPhrase {
    String word;
    int numUsed;

    WordInPhrase(String word, int numUsed) {
        this.word = word;
        this.numUsed = numUsed;
    }
}

//Create a list that takes in words. If a word is in the list, 


/*
Implement a function to return the times of occurrence of a word in a string.

int function Occurrence(String str): -> (number of occurences)

For example:

"In the beginning God created the heavens and the earth."

occurrence of "the": 3

occurrence of "begin": 1

occurrence of "recreate": 0
*/