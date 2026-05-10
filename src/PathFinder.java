import java.util.Scanner;

public class PathFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int INF = 999999;

        System.out.print("Городов: ");
        int n = sc.nextInt();
        String[] cities = new String[n];
        int[][] weights = new int[n][n];

        for (int i = 0; i < n; i++) {
            System.out.print("Город " + i + ": ");
            cities[i] = sc.next();
        }

        System.out.println("Веса:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                weights[i][j] = sc.nextInt();
            }
        }

        int[] dist = new int[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            dist[i] = INF;
            parent[i] = -1;
        }

        System.out.print("Старт: ");
        int start = sc.nextInt();
        dist[start] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u])) u = j;
            }
            if (u == -1 || dist[u] == INF) break;
            visited[u] = true;
            for (int v = 0; v < n; v++) {
                if (!visited[v] && weights[u][v] != INF) {
                    if (dist[u] + weights[u][v] < dist[v]) {
                        dist[v] = dist[u] + weights[u][v];
                        parent[v] = u;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(cities[i] + ": " + (dist[i] == INF ? "inf" : dist[i]) + " (");
            print(i, parent, cities);
            System.out.println(")");
        }
        sc.close();
    }

    private static void print(int curr, int[] p, String[] c) {
        if (curr == -1) return;
        print(p[curr], p, c);
        System.out.print(c[curr] + " ");
    }
}