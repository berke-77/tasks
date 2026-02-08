public class NumberCheck {
    public void checkNumbers() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + " : 3 ve 5'e bölünebilir.");
            }
            else if (i % 3 == 0) {
                System.out.println(i + " : 3'e bölünebilir.");
            }
            else if (i % 5 == 0) {
                System.out.println(i + " : 5'e bölünebilir.");
            }
        }
    }
}
