import java.util.Scanner;

public class GraphLogic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Узлов: ");
        int n = sc.nextInt();
        String[] names = new String[n];
        int[][] matrix = new int[n][n];

        for (int i = 0; i < n; i++) {
            System.out.print("Имя " + i + ": ");
            names[i] = sc.next();
        }

        System.out.println("Матрица:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.print("Старт (индекс): ");
        int start = sc.nextInt();

        System.out.print("DFS: ");
        dfs(start, new boolean[n], matrix, names, n);
        System.out.println();

        System.out.print("BFS: ");
        bfs(start, matrix, names, n);
        System.out.println();

        sc.close();
    }

    private static void dfs(int node, boolean[] visited, int[][] matrix, String[] names, int n) {
        visited[node] = true;
        System.out.print(names[node] + " ");
        for (int i = 0; i < n; i++) {
            if (matrix[node][i] == 1 && !visited[i]) {
                dfs(i, visited, matrix, names, n);
            }
        }
    }

    private static void bfs(int start, int[][] matrix, String[] names, int n) {
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int h = 0, t = 0;

        visited[start] = true;
        queue[t++] = start;

        while (h < t) {
            int node = queue[h++];
            System.out.print(names[node] + " ");
            for (int i = 0; i < n; i++) {
                if (matrix[node][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue[t++] = i;
                }
            }
        }
    }
}