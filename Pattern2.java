public class Pattern2 {

    public static void priyanshi() {

        int n = 8;

        // 🔹 Top full lines
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2 * n + 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 🔻 Top hollow decreasing part
        for (int i = n; i > 1; i--) {

            // Left stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            // Spaces
            for (int j = 0; j < 2 * (n - i) + 2; j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 🔹 Middle full lines
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2 * n + 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 🔻 Middle hollow decreasing part
        for (int i = n; i > 3; i--) {

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            for (int j = 0; j < 2 * (n - i) + 2; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // 🔹 Bottom full lines
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 2 * n + 2; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 🔻 Bottom hollow decreasing part
        for (int i = n; i >= 1; i--) {

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            for (int j = 0; j < 2 * (n - i) + 2; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        priyanshi();
    }
}