public class Task_2 {
    private boolean isCapsLock = false;

    public void capsLock() {
        // Здесь нужно изменить значение флага isCapsLock на противоположное
        isCapsLock = true;
    }

    public void print(String str) {
        // а здесь нужно распечатать строку или в верхнем регистре, или без изменений, учитывая флаг
        if(isCapsLock)
            System.out.println(str.toUpperCase());
        else
            System.out.println(str);
    }

    /*public static void main(String[] args) {
        Task_2 task2 = new Task_2();
        task2.print("jjjj");
        task2.capsLock();
        task2.print("jjjj");
    }*/
}
