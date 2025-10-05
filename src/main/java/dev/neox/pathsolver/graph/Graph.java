package dev.neox.pathsolver.graph;

public interface Graph<V> {

    void addVertex(V vertex);
    void addEdge(V vertex1, V vertex2);
    boolean hasEdge(V vertex1, V vertex2);
    Iterable<V> getNeighbors(V vertex);
}
