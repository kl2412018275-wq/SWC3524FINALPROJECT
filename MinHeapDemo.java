import java.util.PriorityQueue; // <-- required import

public class MinHeapDemo {

    // Simple Min-Heap wrapper using java.util.PriorityQueue
    static class MinHeap {
        private PriorityQueue<Integer> heap;

        public MinHeap() {
            heap = new PriorityQueue<>(); // min-heap by default
        }

        public void insert(int value) {
            heap.add(value);
        }

        public Integer extractMin() {
            return heap.poll(); // returns null if empty
        }

        public Integer peekMin() {
            return heap.peek(); // returns null if empty
        }

        public boolean isEmpty() {
            return heap.isEmpty();
        }

        public int size() {
            return heap.size();
        }
    }

    // Demo main
    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        heap.insert(10);
        heap.insert(3);
        heap.insert(15);
        heap.insert(1);

        System.out.println("Min-Heap size: " + heap.size());
        System.out.println("Min-Heap peek: " + heap.peekMin());
        System.out.println("Min-Heap extract min: " + heap.extractMin()); // should be 1
        System.out.println("Min-Heap extract min: " + heap.extractMin()); // 3
        System.out.println("Remaining size: " + heap.size());
    }
}
