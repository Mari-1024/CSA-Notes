import javax.swing.JOptionPane;
public class IchikawaProject1
{
    public static void main(String[]args)
    {
        //---Part 1---
        
        //3. 2 ints and sum
        int int1 = 15;
        int int2 = 2;
        int sum = int1 + int2;
        
        //4. int and double difference
        int int3 = 51;
        double dub1 = 21.32;
        double difference = int3 - dub1;
        
        //5. 2 doubles and quotient
        double dub2 = 5;
        double dub3 = 3.9;
        double quotient = dub2 / dub3;
        
        //6 2 ints, 1 double and product
        int int4 = 2;
        int int5 = 3;
        double dub4 = 4;
        double product = int4 * int5 * dub4;
        
        //7 Foresthills concatenated
        String str1 = "Forest";
        String str2 = "hills";
        String addedStr = str1 + str2;
        System.out.println("I love " + addedStr);
        
        //8 Escape Sequences
        System.out.println("\\/\\/hat\nup?");
        
        //9. 3 ints operations
        int int6 = 7;
        int int7 = 3;
        int int8 = 9;
        int total = int6 * (int7 + int8);
        
        System.out.println(int6 + "(" + int7 + "+" + int8 + ") = "+ total);
        
        //---Part2---
        
        String input = JOptionPane.showInputDialog("Enter an operation and numbers separeted by commas.\nEx. \"+,3,7,2,6\"");
        
        int inputLength = (input.length() -1);
        int x = 2;
        
        while (inputLength > x-1)
        {
            String ints = input.substring(x,x+1);
            String allInts += ints;
            x += 2;
        }
        
        
    }
}