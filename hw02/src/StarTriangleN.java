class StarTriangleN {
   /**
     * Prints a right-aligned triangle of stars ('*') with N lines.
     * The first row contains 1 star, the second 2 stars, and so on. 
     */
   void starTriangle(int N) {
      // TODO: Fill in this function
      for (int row = 0; row < N; row++) {
         printRepeated(" ", N - row);
         printRepeated("*", row);
         IO.println();
      }
   }

   void printRepeated(String sign, int num) {
      for (int i = 0; i < num; i++) {
         IO.print(sign);
      }
   }
   
   void main(String[] args) {
      starTriangle(10);
   }
}