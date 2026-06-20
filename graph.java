public class graph {
    int vertices;
    int[][] adjacencyMatrix;
    graph(int v) {
        this.vertices = v;
        adjacencyMatrix = new int[vertices][vertices];
    }
    void add_nodes(int source, int destination) {
        adjacencyMatrix[source][destination] = 1;
        adjacencyMatrix[destination][source] = 1;
    }
    void display() {
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(adjacencyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        graph g = new graph(5);
        g.add_nodes(0, 1);
        g.add_nodes(0, 2);
        g.add_nodes(1, 3);
        g.add_nodes(1, 4);
        g.display();
    }
}
