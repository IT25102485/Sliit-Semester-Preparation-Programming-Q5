class Calculator {
    public int add(int i, int j) {
        return i + j;
    }
   
    public int multiply(int i, int j) {
        return i * j;
    }
   
    
    public int square(int i) {
        return i * i;
    }
}
   

public class Main {
    public static void main(String[] args) {
        Calculator calcu = new Calculator();
        
   
        int part1 = calcu.multiply(3, 4);
        int part2 = calcu.multiply(5, 7);
        int sum1 = calcu.add(part1, part2);  
        int result1 = calcu.square(sum1);
        
        System.out.println("Expression 1: (3 * 4 + 5 * 7)^2");
        System.out.println("Result is: " + result1);
        System.out.println(); 
        
        
        int part5 = calcu.add(4, 7);
        int part6 = calcu.add(8, 3);
        int part7 = calcu.square(part5);
        int part8 = calcu.square(part6);
        int result2 = calcu.add(part7, part8);
        
       
        System.out.println("Expression 2: (4+7)^2 + (8+3)^2");
        System.out.println("Result is: " + result2);
    }
}