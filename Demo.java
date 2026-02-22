class Calculator{
    public int add(int a, int b){
        return a + b;
    }
} public class Demo{
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        int a=4;
        int b=5;
        Calculator calculator = new Calculator();
        int result = calculator.add(a, b);
        System.out.println("The result is: " + result);
        System.out.println("This is a simple calculator program."); 
    }   
}
