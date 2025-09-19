public class IchikawaStringMethods
{
    public static void main(String[]args)
    {
       String word = "Hello";
       
        //BeginToEnd
        char firstChar = word.charAt(0);
        String remainingWord = word.substring(1);
        
        String newWord = remainingWord + firstChar;
        System.out.println("1. " + word + " becomes " + newWord);
        
        //EndToBegin
        char lastChar = word.charAt(word.length()-1); //last character
        String remainingWord2 = word.substring(0,word.length()-1);
        
        String newWord2 = lastChar + remainingWord2; //combine all
        System.out.println("2. " + word + " becomes " + newWord2);
        
        //SwitchBeginEnd
        char firstChar2 = word.charAt(0); //first character
        char lastChar2 = word.charAt(word.length()-1); //last character
        String remainingWord3 = word.substring(1, word.length()-1); //middle of string
        
        String newWord3 = lastChar + remainingWord3 + firstChar; //combine all
        System.out.println("3. " + word + " becomes " + newWord3);
        
        //ExtraEnds
        String last2 = word.substring(word.length()-2); //last 2 chars
        
        String newWord4 = last2 + last2 + last2; //combine 
        System.out.println("4. " + word + " becomes " + newWord4);
        
        //Middle2 
        String middle = word.substring(word.length() / 2-1, word.length() / 2 + 1); //middle 2 chars
        
        System.out.println("5. " + word + " becomes " + middle);
        
        //Right2
        String right2 = word.substring(word.length()-2); //last 2 chars
        String remainingWord5 = word.substring(0, word.length()-2); //remaining word
        
        String newWord5 = right2 + remainingWord5; //combine
        
        System.out.println("6. " + word + " becomes " + newWord5);

    }
}