import java.util.Scanner;

// Graph stores the city using an adjacency matrix and adjacency list.
public class Graph {
    int n;
    int max;
    Location[] locations;
    double[][] matrix;
    int[][] list;
    int[] listCount;
    HashTable directory;

    Graph(int max) {
        this.max = max;
        n = 0;
        locations = new Location[max];
        matrix = new double[max][max];
        list = new int[max][max];
        listCount = new int[max];
        directory = new HashTable(max * 2 + 1);
    }

    int findLocation(String name) {
        return directory.search(name);
    }

    void addLocation(String name, String type) {
        if (n == max) {
            System.out.println("Location limit reached.");
            return;
        }
        if (findLocation(name) != -1) {
            System.out.println("Location already exists.");
            return;
        }

        locations[n] = new Location(name, type);
        directory.insert(name, n);
        n++;
    }

    void addRoad(String name1, String name2, double distance) {
        int a = findLocation(name1);
        int b = findLocation(name2);

        if (a == -1 || b == -1) {
            System.out.println("Location not found.");
            return;
        }
        if (a == b || distance <= 0) {
            System.out.println("Enter a valid road and positive distance.");
            return;
        }

        matrix[a][b] = distance;
        matrix[b][a] = distance;
        makeList();
    }

    void removeRoad(String name1, String name2) {
        int a = findLocation(name1);
        int b = findLocation(name2);

        if (a == -1 || b == -1) {
            System.out.println("Location not found.");
            return;
        }

        matrix[a][b] = 0;
        matrix[b][a] = 0;
        makeList();
        System.out.println("Road removed.");
    }

    void makeList() {
        for (int i = 0; i < n; i++) {
            listCount[i] = 0;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] > 0) {
                    list[i][listCount[i]] = j;
                    listCount[i]++;
                }
            }
        }
    }

    void displayLocations() {
        System.out.println("\\n--- LOCATION DIRECTORY ---");
        for (int i = 0; i < n; i++) {
            System.out.println(i + ". " + locations[i].name +
                " (" + locations[i].type + ")");
        }
    }

    void displayList() {
        makeList();
        System.out.println("\\n--- ADJACENCY LIST ---");
        for (int i = 0; i < n; i++) {
            System.out.print(locations[i].name + " -> ");
            for (int j = 0; j < listCount[i]; j++) {
                int neighbour = list[i][j];
                System.out.print(locations[neighbour].name +
                    "(" + matrix[i][neighbour] + " km) ");
            }
            System.out.println();
        }
    }

    void displayMatrix() {
        System.out.println("\\n--- ADJACENCY MATRIX ---");
        System.out.printf("%-18s", "");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-12s", locations[i].name);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%-18s", locations[i].name);
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    System.out.printf("%-12s", "-");
                } else {
                    System.out.printf("%-12.1f", matrix[i][j]);
                }
            }
            System.out.println();
        }
    }

    void showBusiestJunction() {
        int best = 0;
        int bestCount = -1;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] > 0) count++;
            }
            if (count > bestCount) {
                bestCount = count;
                best = i;
            }
        }

        System.out.println("Busiest junction: " + locations[best].name);
        System.out.println("Connected roads: " + bestCount);
    }

    void bfs(int start) {
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int front = 0;
        int rear = 0;

        queue[rear] = start;
        rear++;
        visited[start] = true;

        System.out.print("BFS order: ");
        while (front < rear) {
            int current = queue[front];
            front++;
            System.out.print(locations[current].name + " ");

            for (int i = 0; i < n; i++) {
                if (matrix[current][i] > 0 && !visited[i]) {
                    queue[rear] = i;
                    rear++;
                    visited[i] = true;
                }
            }
        }
        System.out.println();
    }

    void dfsVisit(int current, boolean[] visited) {
        visited[current] = true;
        System.out.print(locations[current].name + " ");

        for (int i = 0; i < n; i++) {
            if (matrix[current][i] > 0 && !visited[i]) {
                dfsVisit(i, visited);
            }
        }
    }

    void dfs(int start) {
        boolean[] visited = new boolean[n];
        System.out.print("DFS order: ");
        dfsVisit(start, visited);
        System.out.println();
    }

    void checkConnected() {
        boolean[] visited = new boolean[n];
        dfsMark(0, visited);

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                System.out.println("City has disconnected areas.");
                return;
            }
        }
        System.out.println("All locations are connected.");
    }

    void dfsMark(int current, boolean[] visited) {
        visited[current] = true;
        for (int i = 0; i < n; i++) {
            if (matrix[current][i] > 0 && !visited[i]) {
                dfsMark(i, visited);
            }
        }
    }

    void shortestRoadCount(int start, int end) {
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];
        int[] queue = new int[n];
        for (int i = 0; i < n; i++) parent[i] = -1;

        int front = 0, rear = 0;
        queue[rear++] = start;
        visited[start] = true;

        while (front < rear) {
            int current = queue[front++];
            if (current == end) break;

            for (int i = 0; i < n; i++) {
                if (matrix[current][i] > 0 && !visited[i]) {
                    visited[i] = true;
                    parent[i] = current;
                    queue[rear++] = i;
                }
            }
        }

        if (!visited[end]) {
            System.out.println("No route found.");
            return;
        }

        System.out.print("Fewest-road route: ");
        printPath(end, parent);
        System.out.println();
    }

    void printPath(int current, int[] parent) {
        if (parent[current] != -1) {
            printPath(parent[current], parent);
            System.out.print(" -> ");
        }
        System.out.print(locations[current].name);
    }

    void dijkstra(int start) {
        double[] distance = new double[n];
        boolean[] visited = new boolean[n];
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            distance[i] = Double.MAX_VALUE;
            parent[i] = -1;
        }
        distance[start] = 0;

        for (int step = 0; step < n; step++) {
            int current = -1;
            double smallest = Double.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!visited[i] && distance[i] < smallest) {
                    smallest = distance[i];
                    current = i;
                }
            }

            if (current == -1) break;
            visited[current] = true;

            for (int j = 0; j < n; j++) {
                if (matrix[current][j] > 0 && !visited[j] &&
                    distance[current] + matrix[current][j] < distance[j]) {
                    distance[j] = distance[current] + matrix[current][j];
                    parent[j] = current;
                }
            }
        }

        System.out.println("\\n--- DISTANCES FROM " + locations[start].name + " ---");
        for (int i = 0; i < n; i++) {
            if (distance[i] == Double.MAX_VALUE) {
                System.out.println(locations[i].name + " : unreachable");
            } else {
                System.out.printf("%s : %.2f km%n", locations[i].name, distance[i]);
            }
        }

        int nearest = -1;
        for (int i = 0; i < n; i++) {
            if (locations[i].type.equalsIgnoreCase("H") &&
                distance[i] < Double.MAX_VALUE &&
                (nearest == -1 || distance[i] < distance[nearest])) {
                nearest = i;
            }
        }

        if (nearest == -1) {
            System.out.println("No hospital is reachable.");
        } else {
            System.out.println("Nearest hospital: " + locations[nearest].name);
            System.out.printf("Distance: %.2f km%n", distance[nearest]);
            System.out.print("Route: ");
            printPath(nearest, parent);
            System.out.println();
        }
    }

    void floydWarshall() {
        double[][] distance = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) distance[i][j] = 0;
                else if (matrix[i][j] > 0) distance[i][j] = matrix[i][j];
                else distance[i][j] = Double.MAX_VALUE / 4;
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (distance[i][k] + distance[k][j] < distance[i][j]) {
                        distance[i][j] = distance[i][k] + distance[k][j];
                    }
                }
            }
        }

        System.out.println("\\n--- ALL-PAIRS SHORTEST DISTANCES ---");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-18s", locations[i].name);
            for (int j = 0; j < n; j++) {
                if (distance[i][j] >= Double.MAX_VALUE / 8) {
                    System.out.printf("%10s", "-");
                } else {
                    System.out.printf("%10.1f", distance[i][j]);
                }
            }
            System.out.println();
        }

        int bestLocation = -1;
        double bestFarthest = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            double farthest = 0;
            for (int j = 0; j < n; j++) {
                if (distance[i][j] > farthest) farthest = distance[i][j];
            }
            if (farthest < bestFarthest) {
                bestFarthest = farthest;
                bestLocation = i;
            }
        }

        if (bestLocation != -1) {
            System.out.println("Suggested fire station: " + locations[bestLocation].name);
            System.out.printf("Farthest shortest distance: %.2f km%n", bestFarthest);
        }
    }

    void kruskal() {
        Edge[] edges = new Edge[n * n];
        int edgeCount = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] > 0) {
                    edges[edgeCount] = new Edge(i, j, matrix[i][j]);
                    edgeCount++;
                }
            }
        }

        // Sort roads by their distance using simple bubble sort.
        for (int i = 0; i < edgeCount - 1; i++) {
            for (int j = 0; j < edgeCount - i - 1; j++) {
                if (edges[j].weight > edges[j + 1].weight) {
                    Edge temp = edges[j];
                    edges[j] = edges[j + 1];
                    edges[j + 1] = temp;
                }
            }
        }

        DisjointSet sets = new DisjointSet(n);
        double total = 0;
        int selected = 0;

        System.out.println("\\n--- KRUSKAL MINIMUM SPANNING TREE ---");
        for (int i = 0; i < edgeCount && selected < n - 1; i++) {
            int a = edges[i].from;
            int b = edges[i].to;

            if (sets.find(a) != sets.find(b)) {
                sets.union(a, b);
                System.out.println(locations[a].name + " - " +
                    locations[b].name + " : " + edges[i].weight + " km");
                total += edges[i].weight;
                selected++;
            }
        }

        if (selected == n - 1) {
            System.out.printf("Total cable length: %.2f km%n", total);
        } else {
            System.out.println("The city graph is disconnected; complete MST is not possible.");
        }
    }

    void prim() {
        boolean[] visited = new boolean[n];
        MinHeap heap = new MinHeap(n * n + 5);
        visited[0] = true;

        for (int j = 0; j < n; j++) {
            if (matrix[0][j] > 0) {
                heap.insert(new Edge(0, j, matrix[0][j]));
            }
        }

        double total = 0;
        int selected = 1;

        System.out.println("\\n--- PRIM MINIMUM SPANNING TREE ---");

        while (!heap.isEmpty() && selected < n) {
            Edge edge = heap.removeMin();

            if (visited[edge.to]) continue;

            visited[edge.to] = true;
            selected++;
            total += edge.weight;

            System.out.println(locations[edge.from].name + " - " +
                locations[edge.to].name + " : " + edge.weight + " km");

            for (int j = 0; j < n; j++) {
                if (matrix[edge.to][j] > 0 && !visited[j]) {
                    heap.insert(new Edge(edge.to, j, matrix[edge.to][j]));
                }
            }
        }

        if (selected == n) {
            System.out.printf("Total cable length: %.2f km%n", total);
        } else {
            System.out.println("The city graph is disconnected; complete MST is not possible.");
        }
    }

    void runMenu() {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\\n========== SMART CITY NETWORK PLANNER ==========");
            System.out.println("1. Location Directory (Hashing)");
            System.out.println("2. City Map (List and Matrix)");
            System.out.println("3. Network Check (BFS and DFS)");
            System.out.println("4. Fibre Network (Kruskal and Prim)");
            System.out.println("5. Emergency Dispatch (Dijkstra)");
            System.out.println("6. Fire Station Planner (Floyd-Warshall)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                displayLocations();
                directory.display();
                System.out.print("Enter location name to search: ");
                String name = input.nextLine();
                int result = findLocation(name);
                if (result == -1) System.out.println("Location not found.");
                else System.out.println("Location found at index " + result);

            } else if (choice == 2) {
                int mapChoice;
                do {
                    System.out.println("\\n1. Show locations");
                    System.out.println("2. Show adjacency list");
                    System.out.println("3. Show adjacency matrix");
                    System.out.println("4. Add road");
                    System.out.println("5. Remove road");
                    System.out.println("6. Busiest junction");
                    System.out.println("0. Back");
                    System.out.print("Choice: ");
                    mapChoice = input.nextInt();
                    input.nextLine();

                    if (mapChoice == 1) displayLocations();
                    else if (mapChoice == 2) displayList();
                    else if (mapChoice == 3) displayMatrix();
                    else if (mapChoice == 4) {
                        System.out.print("First location: ");
                        String a = input.nextLine();
                        System.out.print("Second location: ");
                        String b = input.nextLine();
                        System.out.print("Distance in km: ");
                        double d = input.nextDouble();
                        input.nextLine();
                        addRoad(a, b, d);
                    } else if (mapChoice == 5) {
                        System.out.print("First location: ");
                        String a = input.nextLine();
                        System.out.print("Second location: ");
                        String b = input.nextLine();
                        removeRoad(a, b);
                    } else if (mapChoice == 6) showBusiestJunction();
                } while (mapChoice != 0);

            } else if (choice == 3) {
                System.out.print("Enter starting location: ");
                String startName = input.nextLine();
                int start = findLocation(startName);
                if (start == -1) System.out.println("Location not found.");
                else {
                    bfs(start);
                    dfs(start);
                    checkConnected();
                    System.out.print("Enter destination for fewest-road route: ");
                    int end = findLocation(input.nextLine());
                    if (end == -1) System.out.println("Location not found.");
                    else shortestRoadCount(start, end);
                }

            } else if (choice == 4) {
                kruskal();
                prim();

            } else if (choice == 5) {
                System.out.print("Enter emergency location: ");
                int start = findLocation(input.nextLine());
                if (start == -1) System.out.println("Location not found.");
                else dijkstra(start);

            } else if (choice == 6) {
                floydWarshall();

            } else if (choice == 0) {
                System.out.println("Thank you for using Smart City Planner.");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}
