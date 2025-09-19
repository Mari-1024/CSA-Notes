public class LearningStrings
{
    public static void main(String[]args)
    {
     /*
    The purpose of this file is to go over/practice the String methods
    The following is a partial list of methods defined in the String class:
    Methods of the String class
    1) public int length()
    2) public int indexOf(String anotherString)
    3) public char charAt (int index)
    4) public String substring(int beginIndex)
    5) public String substring(int beginIndex, int endIndex)
    There are 2 more methods that you need to know but we will go over them
    in the future.
    */
        
    //we will test the String methods on the given String variables below...
    String movie = "K-Pop Demon Hunters";
    String str1 = new String("Hello");
    String str2 = "Please Help!!!";
    //-----------------------------------------
    /*
    1) public int length()
    returnType: whole number
    methodName: length
    parameters: none
    Explanation: (empty parentheses)
    */
    //Write code that calls the length() method
    int movieLen = movie.length();
        System.out.println("The length of " + movie + " is " + movieLen);
        
    int len2 = str1.length();
        System.out.println("The length of " + str1 + " is " + len2);
        
    int len3 = str2.length();
        System.out.println("The length of " + str2 + " is " + len3);
    //-----------------------------------------
    /*
    2) public int indexOf(String anotherString)
    returnType: int
    methodName: indexOf
    parameters: String anotherString
    Explanation: where is the index of character __
    */
    //Write code that calls the indexOf() method
    int index1 = movie.indexOf("K");
        System.out.println("The position/index of K in " + movie +  " is " + index1);
        
   int index2 = movie.indexOf("!");
        System.out.println("The position/index of ! in " + movie +  " is " + index2);
    //-----------------------------------------
    /*
    3) public char charAt (int index)
    returnType: character
    methodName: charAt
    parameters: number with an index
    Explanation: 
    */
    //Write code that calls the charAt() method
    char c1 = movie.charAt(1);
        System.out.println("The character of the postion 1 of " + movie + " is " + c1);
        
    char c2 = movie.charAt(10);
        System.out.println("The character of the postion 10 of " + movie + " is " + c2);
        
    //char c3 = movie.charAt(100);
        //System.out.println("The character of the postion 100 of " + movie + " is " + c3); runtime error

    //-----------------------------------------
    /*
    4) public String substring(int beginIndex)
    returnType: String
    methodName: subString
    parameters: begin int
    Explanation:
    */
    //Write code that calls the substring(int) method
    String s1 = movie.substring(19); //includes int
        System.out.println("The substring starting at 19 is " + s1);

    //-----------------------------------------
    /*
    5) public String substring(int beginIndex, int endIndex)
    returnType: String
    methodName: subString
    parameters: int, int
    Explanation: yesss
    */
    //Write code that calls the substring(int,int) method
    String s2 = movie.substring(6, 11);
         System.out.println("The substring between 6-11 is " + s2);
         
    String s3 = movie.substring(12,19);
         System.out.println("The substring between 12-19 is " + s3);
         
    //Please help!!
    int index6 = str2.indexOf("H");
    int index7 = str2.indexOf("!");
    
    String s4 = str2.substring(index6, index7);
        System.out.println(s4);   
    }
}