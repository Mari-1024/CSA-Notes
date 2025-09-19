public class LearningOperators
{
    public static void main(String[]args)
    {
        //Exercise 1
        int  a = 49, b = 31, c = 10;
        
        int x = a + b;
        int y = a - c;
        int z = c * a;
        int w = b / c;
        
        int q = (c * b) - (c * a);
        
        System.out.println("Addition: " + a  + " + " + b + " = " + x);
        System.out.println("Subraction: " + a  + " - " + c + " = " + y);
        System.out.println("Multiplication: " + c  + " * " + a + " = " + z);
        System.out.println("Division: " + b  + " / " + c + " = " + w);
        
        System.out.println("Question 4: " + c + "(" + b + " -    " + a + ") = " + q);
        
        //Exercise 2
        String food = "ramen", color = "blue";
        String newFood = color + food;
        
        String animal = "raccoon";
        
        System.out.println("I love to eat "+ newFood + " and my favorite animal is a " + animal);
        
        //Exercise 3
        String rainbow = "Rainbow";
        double s = 6;
       
    }
}