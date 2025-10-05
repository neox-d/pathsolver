package dev.neox.pathsolver.graph;

import java.util.ArrayList;

public class Vertex {

    private String data;
    private ArrayList<Edge> edges;

    public Vertex(String data) {
        this.data = data;
        this.edges = new ArrayList<Edge>();
    }

    public void addEdge(Vertex destination, int weight) {
        this.edges.add(new Edge(this, destination, weight));
    }

    public void removeEdge(Vertex destination) {
        this.edges.removeIf(edge -> edge.getDestination().equals(destination));
    }

    public String getData() {
        return this.data;
    }

    public ArrayList<Edge> getEdges() {
        return this.edges;
    }

    public void print() {

    }
}
