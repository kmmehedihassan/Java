import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class Lab9Ex1 {
  public static final String INPUT_FILE = "magicsquares.txt";
  
  public static void main(String args[]) {
    Scanner in;
    Square sq1, sq2, sq3, sq4, sq5, sqIn;

    // Create some possible magic squares for testing
    sq1 = new Square(3);
    sq1.fill(new int[] { 8, 1, 6, 3, 5, 7, 4, 9, 2 });
    System.out.println("Square 1:\n" + sq1);

    sq2 = new Square(3);
    sq2.fill(new int[] { 1, 1, 1, 5, 5, 5, 0, 9, 9 });
    System.out.println("Square 2:\n" + sq2);

    sq3 = new Square(4);
    sq3.fill(new int[] { 10, 3, 13, 8, 5, 16, 2, 11, 4, 9, 7, 14, 15, 6, 12, 1 });
    System.out.println("Square 3:\n" + sq3);

    sq4 = new Square(5);
    sq4.fill(new int[] { 21, 3, 4, 12, 25, 15, 17, 6, 19, 8, 
                           10, 24, 13, 2, 16, 18, 7, 20, 9, 11,
                           1, 14, 22, 5, 23 });
    System.out.println("Square 4:\n" + sq4);

    sq5 = new Square(3);
    sq5.fill(new int[] { 1, 2, 3, 3, 2, 1, 1, 1, 11 });
    System.out.println("Square 5:\n" + sq5);

    // Uncomment these tests as you complete each exercise.
    // Test if Exercise 1 code works
    System.out.println("Testing checkRows():");
    verify(3, sq1.checkRows(), "sq1.checkRows()");
    verify(1, sq2.checkRows(), "sq2.checkRows()");
    verify(4, sq3.checkRows(), "sq3.checkRows()");
    verify(5, sq4.checkRows(), "sq4.checkRows()");
    verify(0, sq5.checkRows(), "sq5.checkRows()");

    // Test if Exercise 2 code works
    System.out.println("\nTesting checkColumns():");
    verify(3, sq1.checkColumns(), "sq1.checkColumns()");
    verify(2, sq2.checkColumns(), "sq2.checkColumns()");
    verify(4, sq3.checkColumns(), "sq3.checkColumns()");
    verify(3, sq4.checkColumns(), "sq4.checkColumns()");
    verify(1, sq5.checkColumns(), "sq5.checkColumns()");

    // Test if Exercise 3 code works
    System.out.println("\nTesting checkDiagonals():");
    verify(2, sq1.checkDiagonals(), "sq1.checkDiagonals()");
    verify(1, sq2.checkDiagonals(), "sq2.checkDiagonals()");
    verify(2, sq3.checkDiagonals(), "sq3.checkDiagonals()");
    verify(1, sq4.checkDiagonals(), "sq4.checkDiagonals()");
    verify(0, sq5.checkDiagonals(), "sq5.checkDiagonals()");

    // Test if Exercise 4 code works
    System.out.println("\nTesting checkValues():");
    verify(0, sq1.checkValues(), "sq1.checkValues()");
    verify(6, sq2.checkValues(), "sq2.checkValues()");
    verify(0, sq3.checkValues(), "sq3.checkValues()");
    verify(0, sq4.checkValues(), "sq4.checkValues()");
    verify(6, sq5.checkValues(), "sq5.checkValues()");
    
    // --- Exercise 5: Reading squares from the file ---
    System.out.println("\nReading squares from " + INPUT_FILE + ":");
    try {
      // The following creates a Scanner for the file.
      in = new Scanner(new FileReader(INPUT_FILE));
      // Read squares until no more are found in the file.
      sqIn = new Square(0); // temporary; will be reinitialized by read()
      while (sqIn.read(in)) {
        System.out.println("\nInput square:");
        System.out.println(sqIn);
        if (sqIn.isMagic()) {
          System.out.println("IS a magic square.");
        } else {
          System.out.println("is NOT a magic square.");
        }
      }
    } catch (FileNotFoundException fnf) {
      System.out.println("File not found: " + INPUT_FILE);
    }
    
    System.out.println("\nEnd of processing.");
  }
  
  public static void verify(int expected, int result, String action) {
    if (expected == result) {
      System.out.printf("Test succeeded: %s\n", action);
    } else {
      System.out.printf("Test FAILED (expected %d, got %d): %s\n", expected, result, action);
    }
  }
}

class Square {
  private int[][] array;
  
  public Square(int dim) {
    this.array = new int[dim][dim];
  }
  
  // This method is used as a quick way to get data into the square for testing.
  public void fill(int[] data) {
    int pos = 0;
    for (int r = 0; r < array.length; r++) {
      for (int c = 0; c < array[r].length; c++) {
        if (pos < data.length) {
          array[r][c] = data[pos++];
        }
      }
    }
  }
  
  // Returns true if the square is a magic square.
  public boolean isMagic() {
    boolean rows = checkRows() == array.length;
    boolean columns = checkColumns() == array[0].length;
    boolean diagonals = checkDiagonals() == 2;
    boolean values = checkValues() == 0;
    return rows && columns && diagonals && values;
  }
  
  // Returns the magic constant calculated as (n*(n²+1))/2.
  public int magicConstant() {
    int squareSize = array.length;
    return (squareSize * (squareSize * squareSize + 1)) / 2;
  }
  
  // Exercise 1: Count rows whose sum equals the magic constant.
  public int checkRows() {
    int result = 0;
    int magic = magicConstant();
    for(int r = 0; r < array.length; r++) {
      int sum = 0;
      for (int c = 0; c < array[r].length; c++) {
        sum += array[r][c];
      }
      if (sum == magic) {
        result++;
      }
    }
    return result;
  }

  // Exercise 2: Count columns whose sum equals the magic constant.
  public int checkColumns() {
    int result = 0;
    int magic = magicConstant();
    int n = array.length;
    for (int c = 0; c < n; c++) {
      int sum = 0;
      for (int r = 0; r < n; r++) {
        sum += array[r][c];
      }
      if (sum == magic) {
        result++;
      }
    }
    return result;
  }

  // Exercise 3: Count the two diagonals that sum to the magic constant.
  public int checkDiagonals() {
    int result = 0;
    int magic = magicConstant();
    int n = array.length;
    int sumPrimary = 0;
    int sumSecondary = 0;
    for (int i = 0; i < n; i++) {
      sumPrimary += array[i][i];
      sumSecondary += array[i][n - 1 - i];
    }
    if (sumPrimary == magic) result++;
    if (sumSecondary == magic) result++;
    return result;
  }
  
  // Exercise 4: Count the number of "wrong" values (out-of-range or duplicates).
  // For example, for the square:
  //    1 2 3
  //    1 5 6
  //    1 2 10
  // the method should return 4.
  public int checkValues() {
    int wrong = 0;
    int n = array.length;
    int maxValue = n * n;
    int[] counts = new int[maxValue + 1]; // index 0 unused

    // Check each value in the square.
    for (int r = 0; r < n; r++) {
      for (int c = 0; c < n; c++) {
        int val = array[r][c];
        if (val < 1 || val > maxValue) {
          wrong++; // value out of valid range
        } else {
          counts[val]++;
        }
      }
    }
    // Each extra occurrence of a valid number counts as a wrong value.
    for (int i = 1; i <= maxValue; i++) {
      if (counts[i] > 1) {
        wrong += counts[i] - 1;
      }
    }
    return wrong;
  }
  
  // Exercise 5: Read a square from input.
  public boolean read(Scanner in) {
    boolean read = false;
    try {
      // Read the dimension (skip blank lines if any)
      String line = "";
      while (in.hasNextLine() && (line = in.nextLine().trim()).equals("")) {
        // Skip empty lines
      }
      if (line.equals("")) return false;
      
      int squareSize = Integer.parseInt(line);
      array = new int[squareSize][squareSize];
      
      // Read each row of the square.
      for (int r = 0; r < squareSize; r++) {
        if (!in.hasNextLine()) {
          System.out.println("Not enough rows provided for size " + squareSize);
          return false;
        }
        String rowLine = in.nextLine().trim();
        String[] tokens = rowLine.split("\\s+");
        if (tokens.length < squareSize) {
          System.out.println("Not enough numbers in row " + (r + 1));
          return false;
        }
        for (int c = 0; c < squareSize; c++) {
          array[r][c] = Integer.parseInt(tokens[c]);
        }
      }
      read = true;
    } catch (Exception e) {
      System.out.println("Error reading square: " + e.getMessage());
      return false;
    }
    return read;
  }
  
  public String toString() {
    String result = "";
    for (int r = 0; r < array.length; r++) {
      for (int c = 0; c < array[r].length; c++) {
        result += String.format("%4d", array[r][c]);
      }
      result += "\n";
    }
    return result;
  }
}
