public class Pattern1 {

    public static void priyanshi() {

        // 1. Top Border
        for (int i = 0; i < 18; i++) {
            System.out.print("*");
        }
        System.out.println();

        int stop = 1;

        // 2. Upper Tapering Section
        for (int rep = 0; rep < 7; rep++) {
            int space = 4;

            for (int i = 7; i >= stop; i--) {

                // Left stars
                for (int j = 0; j < i; j++) {
                    System.out.print("*");
                }

                // Spaces
                for (int j = 0; j < space; j++) {
                    System.out.print(" ");
                }

                // Right stars
                for (int j = 0; j < i; j++) {
                    System.out.print("*");
                }

                System.out.println();
                space += 2;
            }

            if (rep == 0) {
                stop += 2;
            } else {
                stop += 1;
            }
        }

        int space = 4;

        // 3. Middle Bridge Section
        for (int rep = 0; rep < 5; rep++) {

            if (rep == 2) {
                // 6 stars each side
                for (int i = 0; i < 6; i++) {
                    System.out.print("*");
                }

                for (int i = 0; i < space + 2; i++) {
                    System.out.print(" ");
                }

                for (int i = 0; i < 6; i++) {
                    System.out.print("*");
                }

            } else {
                // 7 stars each side
                for (int i = 0; i < 7; i++) {
                    System.out.print("*");
                }

                for (int i = 0; i < space; i++) {
                    System.out.print(" ");
                }

                for (int i = 0; i < 7; i++) {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        priyanshi();
    }
}
