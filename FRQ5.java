public class FRQ5 {
    public static void main(String[] args) {
        //ascending
        for (int rows = 1; rows <= 10; rows++) {
            for (int cols = 1; cols <= rows; cols++) {
                System.out.print("* ");
            }
        System.out.println();
        }

        //descending
        for (int rows = 10; rows >= 1; rows--) {
            for (int cols = 1; cols <= rows; cols++) {
                System.out.print("* ");
            }
        System.out.println();
        }
    }
}