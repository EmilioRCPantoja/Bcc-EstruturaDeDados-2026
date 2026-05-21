public interface Fila {
    void enqueue(int v) throws Exception;
    int dequeue() throws Exception;
    boolean isEmpty();
    void reset();
}
