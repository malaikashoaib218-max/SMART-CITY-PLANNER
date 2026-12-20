// Custom Min Heap used by Prim's algorithm.
public class MinHeap {
    Edge[] heap;
    int count;

    MinHeap(int capacity) {
        heap = new Edge[capacity + 1];
        count = 0;
    }

    boolean isEmpty() {
        return count == 0;
    }

    void insert(Edge edge) {
        count++;
        int i = count;

        while (i > 1 && edge.weight < heap[i / 2].weight) {
            heap[i] = heap[i / 2];
            i = i / 2;
        }
        heap[i] = edge;
    }

    Edge removeMin() {
        Edge answer = heap[1];
        Edge last = heap[count];
        count--;

        int parent = 1;
        int child;

        while (parent * 2 <= count) {
            child = parent * 2;

            if (child + 1 <= count &&
                heap[child + 1].weight < heap[child].weight) {
                child++;
            }

            if (last.weight <= heap[child].weight) {
                break;
            }

            heap[parent] = heap[child];
            parent = child;
        }

        if (count > 0) {
            heap[parent] = last;
        }
        return answer;
    }
}
