// This class stores one road between two locations.
public class Edge {
    int from;
    int to;
    double weight;

    Edge(int from, int to, double weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }
}
