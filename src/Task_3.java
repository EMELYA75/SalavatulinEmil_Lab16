public class Task_3 {
    static int numberOfRepeats(String text, String substring) {
        int countRepeats = 0;
        while (text.contains(substring)){
            countRepeats += 1;
            text = text.substring(text.indexOf(substring) + substring.length());
        }
        return countRepeats;
    }

    public static void main(String[] args) {
        System.out.println(numberOfRepeats("раз два три, раз два три", "раз")); // вернёт 2
        System.out.println(numberOfRepeats("Hello, world!", "goodbye")); // вернёт 0
    }
}
