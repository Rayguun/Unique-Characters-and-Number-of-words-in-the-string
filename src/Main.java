
import java.util.List;
import java.util.ArrayList;
public class Main
{
    public static void main(String[] args) {
        
        boolean isUnique = true;
        
        List<Character> uniqueCharacters = new ArrayList<>();
        String phrase = ("the quick brown lazy");
        
        phrase = phrase.toLowerCase();
        

        char[] letters = phrase.toCharArray();
        for (int i = 0; i < letters.length; i++){
            
            if (uniqueCharacters.contains(letters[i])){
                if (letters[i] == (' ')){
                
                }else{
                    System.out.println(letters[i]);
                    isUnique = false;
                    break;
                }
            }
            else{
                uniqueCharacters.add(letters[i]);
            }
        }
        System.out.println();
        System.out.println("The string has unique characters: " + isUnique);
        System.out.println();
        System.out.println("The number of words program: ");

        //Uncomment this line to get the other program to run
        //NumberOfWords.run();
		
	}
}

