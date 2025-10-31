public class Task_5 {
    public static String capitalize(String str) {
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String fixText(String text) {
        // Реализуйте этот метод
        String result = text;
        result = result.replace("„", "«");
        result = result.replace("“", "»");
        result = result.replace("цевилизаций", "цивилизаций");
        result = result.trim();
        result = capitalize(result);
        return result;
    }

    public static void main(String[] args) {

        String text = "    история каждой из крупных галактических цевилизаций может быть разделена на три различные, " +
                "ярко выраженные фазы: Борьба за выживание, Любопытство и Утонченность, также именуемые фазами " +
                "„Как?“, „Зачем?“ и „Где?“. Пример: если для первой фазы характерен вопрос: „Как бы нам поесть?“," +
                " а для второй „Зачем мы едим?“, то третья отличается вопросом: „Где бы нам лучше поужинать?“.   ";

        System.out.println(fixText(text));
    }
}
