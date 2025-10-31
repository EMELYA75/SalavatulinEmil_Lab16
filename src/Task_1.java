public class Task_1 {
    public String fixString(String str) {
        if (str.isBlank()) {
            System.out.println("Вы ничего не ввели!");
            return null;// либо return "";
        }
        else
            return str.trim();
    }

    public static void main(String[] args) {
        Task_1 task_1 = new Task_1();
        System.out.println(task_1.fixString("   "));
        System.out.println(task_1.fixString(""));
        System.out.println(task_1.fixString("FFFF"));
        System.out.println(task_1.fixString("  FFFF  "));
    }
}
