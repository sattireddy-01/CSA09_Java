package Training;

public class Str {
    public static void main(String[] args) {
        String a = "a1b2c3";

        String result = 
            String.valueOf(a.charAt(0)).repeat(Character.getNumericValue(a.charAt(1))) +
            String.valueOf(a.charAt(2)).repeat(Character.getNumericValue(a.charAt(3))) +
            String.valueOf(a.charAt(4)).repeat(Character.getNumericValue(a.charAt(5)));

        System.out.println(result); 
    }
}
