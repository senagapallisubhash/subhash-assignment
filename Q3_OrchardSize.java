// Program to find sizes of all orchards (connected 'T')

public class Q3_OrchardSize {

    // Directions for 8 movements (including diagonals)
    static int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

    // DFS function to count connected trees
    public static int dfs(char[][] grid, boolean[][] visited, int x, int y) {

        // Mark current cell as visited
        visited[x][y] = true;

        int count = 1; // count this tree

        // Explore all 8 directions
        for (int i = 0; i < 8; i++) {
            int newX = x + dx[i];
            int newY = y + dy[i];

            // Check boundaries + valid tree + not visited
            if (newX >= 0 && newY >= 0 &&
                newX < grid.length && newY < grid[0].length &&
                grid[newX][newY] == 'T' && !visited[newX][newY]) {

                count += dfs(grid, visited, newX, newY);
            }
        }

        return count;
    }

    public static void main(String[] args) {

        // Given matrix
        char[][] grid = {
                {'O','T','O','O'},
                {'O','T','O','T'},
                {'T','T','O','T'},
                {'O','T','O','T'}
        };

        boolean[][] visited = new boolean[grid.length][grid[0].length];

        System.out.print("Orchard Sizes: ");

        // Traverse matrix
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                // If tree and not visited → new orchard
                if (grid[i][j] == 'T' && !visited[i][j]) {
                    int size = dfs(grid, visited, i, j);
                    System.out.print(size + " ");
                }
            }
        }
    }
}