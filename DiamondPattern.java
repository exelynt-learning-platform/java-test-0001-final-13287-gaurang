
public class DiamondPattern {
	public static void main(String[] args) {

        int rows = 5;

        // Top half including the center
        for (int i = 0; i < rows; i++) {

            // left space
            for (int s = 0; s < rows - i - 1; s++) {
                System.out.print(" ");
            }

            System.out.print("*");

            // space between stars
            if (i != 0) {
                int gap = (i * 2) - 1;
                for (int k = 0; k < gap; k++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }

        // Bottom half
        for (int i = rows - 2; i >= 0; i--) {

            for (int s = 0; s < rows - i - 1; s++) {
                System.out.print(" ");
            }

            System.out.print("*");

            if (i != 0) {
                int gap = (i * 2) - 1;
                for (int k = 0; k < gap; k++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
