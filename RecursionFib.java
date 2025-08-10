package Training;

public class RecursionFib {
    public static void main(String args[]) {
        System.out.print("0 1 ");  // Starting values
        fibonacci(0, 1, 2);        // We already printed 2 numbers, so count starts from 2
    }

    public static void fibonacci(int num1, int num2, int count) {
        if (count == 5)  // Stop after printing 5 numbers total
            return;
        
        int sum = num1 + num2;
        System.out.print(sum + " ");
        fibonacci(num2, sum, count + 1);
    }
}
