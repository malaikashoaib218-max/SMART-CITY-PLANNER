# SmartCityConnect

## Project description
SmartCityConnect is a Java console application for planning and managing a sample city's road network. It demonstrates hashing and graph algorithms for location lookup, road-network representation, connectivity checks, minimum spanning trees, emergency routing, and fire-station planning.

**Course:** Data Structures Lab (CS 216L)  
**Language / IDE:** Java / Eclipse  
**Project type:** Individual lab mini project

## City network graph
The following graph is generated from the locations and roads stored in `data/city.txt`. Edge labels show road distances in kilometres. `H` means hospital and `N` means a normal location.

![SmartCityConnect city graph](assets/city_graph.png)

## Project structure
```text
SmartCityConnect/
├── src/
│   ├── Main.java
│   ├── Graph.java
│   ├── HashTable.java
│   ├── Location.java
│   ├── Edge.java
│   ├── MinHeap.java
│   └── DisjointSet.java
├── data/
│   └── city.txt
├── assets/
│   └── city_graph.png
├── Screenshots/
│   └── (add the six real console screenshots here)
└── README.md
```

The supplied city file contains **15 locations and 25 roads**, meeting the assignment minimum of at least 15 locations and 25 roads.

## How to run in Eclipse
1. Extract the project ZIP.
2. Open Eclipse and choose **File → Import → General → Existing Projects into Workspace**.
3. Browse to the `SmartCityConnect` folder (the folder containing `.project`, `src`, and `data`).
4. Select the project and click **Finish**.
5. Expand `src`, open `Main.java`, and choose **Run As → Java Application**.
6. If the program cannot find `city.txt`, open **Run → Run Configurations → Arguments** and set **Working Directory** to the project folder containing `data`.
7. Use the console menu to select modules 1–6. Enter location names exactly as they appear in `data/city.txt`.

## Modules and output screenshots
Capture screenshots from the Eclipse Console after running each module. Save the images in the `Screenshots` folder using the exact filenames below. Then the images will appear here in GitHub.

### 1. Location Directory – Hashing
Displays the locations and the custom hash table. The hash table uses a string hash function and separate chaining.

![Location Directory output](Screenshots/01_Location_Directory.png)

### 2. City Map – Graph Representation
Displays the locations, adjacency list, adjacency matrix, road addition/removal options, and busiest junction option.

![City Map output](Screenshots/02_City_Map.png)

### 3. Network Check – BFS and DFS
Displays BFS and DFS traversal from a chosen starting location, checks connectivity, and finds a route with the fewest roads using BFS.

![Network Check output](Screenshots/03_Network_Check.png)

### 4. Fibre Network Planner – Kruskal and Prim
Displays the minimum spanning tree roads and total cable length using Kruskal's algorithm (with Disjoint Set) and Prim's algorithm (with a custom Min-Heap).

![Fibre Network output](Screenshots/04_Fibre_Network.png)

### 5. Emergency Dispatch – Dijkstra
Displays shortest distances from the selected emergency location and identifies the nearest reachable hospital with its route.

![Emergency Dispatch output](Screenshots/05_Emergency_Dispatch.png)

### 6. Fire Station Planner – Floyd-Warshall
Displays all-pairs shortest distances and recommends a location based on the smallest farthest shortest distance.

![Fire Station Planner output](Screenshots/06_Fire_Station_Planner.png)

> **Screenshot reminder:** The six screenshot files above must be captured from your actual Eclipse program and added to the `Screenshots` folder. Do not leave the screenshot placeholders empty in the final GitHub submission.

## Data structures and algorithms
- **Hash Table:** custom string hash function with separate chaining.
- **Graph:** adjacency matrix and adjacency list.
- **BFS:** breadth-first traversal and fewest-road route.
- **DFS:** depth-first traversal and connectivity check.
- **Kruskal:** minimum spanning tree using a custom Disjoint Set (Union-Find).
- **Prim:** minimum spanning tree using a custom Min-Heap.
- **Dijkstra:** single-source shortest paths using a matrix-based implementation.
- **Floyd-Warshall:** all-pairs shortest paths.

## Time complexity
Let `V` be the number of locations and `E` the number of roads. Complexities below describe the algorithms as implemented in this project (the graph uses an adjacency matrix).

| Data structure / algorithm | Time complexity | Explanation |
|---|---:|---|
| Hash function | O(L) | `L` is the number of characters in the location name. |
| Hash table search / insert / delete | Average O(L + α), worst O(L + V) | Separate chaining; `L` is key length and `α` is the load factor. A long chain can require linear time. |
| Build adjacency list from matrix | O(V²) | Scans the full matrix. |
| BFS traversal | O(V²) | Each visited vertex scans a full matrix row. |
| DFS traversal | O(V²) | Each visited vertex scans a full matrix row. |
| Connectivity check | O(V²) | Uses matrix-based DFS. |
| Fewest-road route (BFS) | O(V²) | Uses BFS over the adjacency matrix. |
| Dijkstra | O(V²) | Finds the next minimum by scanning vertices and scans matrix rows. |
| Floyd-Warshall | O(V³) | Three nested loops over vertices. |
| Kruskal | O(E² + E·V) | Edges are sorted with bubble sort; the conservative bound allows linear-time Union-Find operations. |
| Prim | O(V² + E log E) | Matrix scans plus Min-Heap insert/remove operations. |

## Files
- `Main.java`: loads the city data and starts the menu.
- `Graph.java`: graph representation and graph algorithms.
- `HashTable.java`: custom hash table using separate chaining.
- `Location.java`: stores a location's name and type.
- `Edge.java`: stores a road's endpoints and weight.
- `MinHeap.java`: custom minimum heap for Prim's algorithm.
- `DisjointSet.java`: Union-Find structure for Kruskal's algorithm.
- `data/city.txt`: city locations and road distances.


