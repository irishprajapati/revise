package claude.Day1.Exercise1;

public class ex2 {

    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            if (i % 3 == 0) {
                continue;
            }
            if (i > 7) {
                break;
            }
            System.out.println(i);
        }
    }
}
