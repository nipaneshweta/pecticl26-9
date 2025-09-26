public class StringManipulation {
    public static void main(String[] args) {
        String original = " Java Programming ";

        // 1. Trim whitespace
        String trimmed = original.trim(); // "Java Programming"

        // 2. Convert to uppercase
        String upper = trimmed.toUpperCase(); // "JAVA PROGRAMMING"

        // 3. Get a substring starting from index 5
        String program = upper.substring(5); // "PROGRAMMING"

        System.out.println(program);
    }
}