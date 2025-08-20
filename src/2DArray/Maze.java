import java.util.ArrayList;
import java.util.Scanner;

public class Maze {
    public static void main(String[] args){
        Scanner scnr = new Scanner(System.in);
        ArrayList<String> rows = new ArrayList<>();
        String line;

        System.out.println("Enter the maze row by row (comma-separated), then press ENTER on an empty line to finish:");
        
        while (scnr.hasNextLine()) {
            line = scnr.nextLine().trim();
            if (line.isEmpty()) break;
            rows.add(line);
        }
        scnr.close();

        if (rows.isEmpty()) {
            System.out.println("Error: No maze input provided.");
            return;
        }

        System.out.println("\nMaze Input:");
        for (String row : rows) {
            System.out.println(row);
        }

        int numRows = rows.size();
        String[] firstRow = rows.get(0).split(",");
        int numCols = firstRow.length;
        int[][] maze = new int[numRows][numCols];

        // Validate input
        for (int i = 0; i < numRows; i++) {
            String[] numbers = rows.get(i).split(",");
            if (numbers.length != numCols) {
                System.out.println("Error: Inconsistent row lengths in input.");
                return;
            }
            for (int j = 0; j < numCols; j++) {
                maze[i][j] = Integer.parseInt(numbers[j].trim());
            }
        }

        // Print the maze as a grid for debugging
        System.out.println("\nMaze:");
        for (int[] row : maze) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        String path = findPath(maze);
        System.out.println("\n" + path);
    }

    public static String findPath(int[][] maze) {
        int numRows = maze.length;
        int numCols = maze[0].length;
        boolean[][] visited = new boolean[numRows][numCols];
        ArrayList<String> path = new ArrayList<>();

        if (findPathUtil(maze, 0, 0, numRows - 1, numCols - 1, visited, path)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Ophelia, I found a path!\n");
            for (String p : path) {
                sb.append(p).append("\n");
            }
            sb.append("Found the end of the maze!");
            return sb.toString();
        } else {
            return "No path found!";
        }
    }

    private static boolean findPathUtil(int[][] maze, int i, int j, int destI, int destJ, boolean[][] visited, ArrayList<String> path) {
        if (!isValidMove(maze, i, j, visited)) {
            return false;
        }

        visited[i][j] = true;
        path.add(i + "," + j);

        if (i == destI && j == destJ) {
            return true;
        }

        // Movement order: Right → Down → Left → Up
        if (findPathUtil(maze, i, j + 1, destI, destJ, visited, path)) return true; // Right
        if (findPathUtil(maze, i + 1, j, destI, destJ, visited, path)) return true; // Down
        if (findPathUtil(maze, i, j - 1, destI, destJ, visited, path)) return true; // Left
        if (findPathUtil(maze, i - 1, j, destI, destJ, visited, path)) return true; // Up

        // Backtrack
        path.remove(path.size() - 1);
        visited[i][j] = false;
        return false;
    }

    private static boolean isValidMove(int[][] maze, int i, int j, boolean[][] visited) {
        int numRows = maze.length;
        int numCols = maze[0].length;

        return i >= 0 && i < numRows && j >= 0 && j < numCols && maze[i][j] == 1 && !visited[i][j];
    }
}