public class StarTriangle5 {
   /**
     * Prints a right-aligned triangle of stars ('*') with 5 lines.
     * The first row contains 1 star, the second 2 stars, and so on. 
     */
   public static void starTriangle5() {
      // TODO: Fill in this function
      int numBlanks, numStars;
      for (int i = 1; i <= 5; i++) {
         numBlanks = 5 - i;
         numStars = i;
         for (int j = 0; j < numBlanks; j++) {
            IO.print(" ");
         }
         for (int j = 0; j < numStars; j++) {
            IO.print("*");
         }
         IO.println();
      }
   }
   
   public static void main(String[] args) {
      starTriangle5();
   }
}