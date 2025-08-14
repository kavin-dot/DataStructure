package Typecasting;

public class DijkstraGraphMatrix {
	static int[][] adjacencyMatrix;
	static int numVertices;
	public DijkstraGraphMatrix(int numVertices) {
		DijkstraGraphMatrix.numVertices=numVertices;
		adjacencyMatrix =new int[numVertices][numVertices];
	}
	public static void addEdge(int src,int dest, int weight) {
		adjacencyMatrix[src] [dest]=weight;
	}
	public static void main(String[] args) {
		DijkstraGraphMatrix ds=new DijkstraGraphMatrix(6);
		addEdge(0,1,4); 
	}
}
