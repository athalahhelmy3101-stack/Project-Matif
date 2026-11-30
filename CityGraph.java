import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CityGraph {
    private final Map<String, Vertex> vertices = new LinkedHashMap<>();
    private final Map<String, List<Edge>> adjacency = new LinkedHashMap<>();

    public void addVertex(String id, String name, boolean isTarget) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode vertex tidak boleh kosong.");
        }
        String normalizedId = id.trim().toUpperCase();
        vertices.put(normalizedId, new Vertex(normalizedId, name, isTarget));
        adjacency.computeIfAbsent(normalizedId, key -> new ArrayList<>());
    }

    public void addUndirectedEdge(String from, String to, double distance, double congestion) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Vertex edge tidak boleh null.");
        }
        String fromId = from.trim().toUpperCase();
        String toId = to.trim().toUpperCase();
        if (!vertices.containsKey(fromId) || !vertices.containsKey(toId)) {
            throw new IllegalArgumentException("Edge menggunakan vertex yang tidak ditemukan: " + fromId + " -> " + toId);
        }
        if (Double.isNaN(distance) || Double.isNaN(congestion) || distance < 0 || congestion < 0) {
            throw new IllegalArgumentException("Jarak dan kepadatan edge tidak boleh negatif atau NaN.");
        }

        adjacency.get(fromId).add(new Edge(fromId, toId, distance, congestion));
        adjacency.get(toId).add(new Edge(toId, fromId, distance, congestion));
    }

    public Vertex getVertex(String id) {
        if (id == null) {
            return null;
        }
        return vertices.get(id.trim().toUpperCase());
    }

    public List<Edge> getNeighbors(String id) {
        if (id == null) {
            return new ArrayList<>();
        }
        String normalizedId = id.trim().toUpperCase();
        if (!adjacency.containsKey(normalizedId)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(adjacency.get(normalizedId));
    }

    public List<String> getAllVertexIds() {
        return new ArrayList<>(vertices.keySet());
    }
}
