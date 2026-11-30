import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.ArrayDeque;
import java.util.Queue;

public class GraphAlgoritma {
    public static List<String> bfs(CityGraph graph, String startId) {
        Set<String> allIds = new LinkedHashSet<>(graph.getAllVertexIds());
        String start = normalizeAndValidate(graph, startId);

        List<String> order = new ArrayList<>();
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new ArrayDeque<>();
        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String current = queue.remove();
            order.add(current);
            for (Object edge : getNeighborObjects(graph, current)) {
                Object destination = readObjectProperty(edge,
                        new String[]{"getTo", "getDestination", "getTarget", "getId"},
                        new String[]{"to", "destination", "target", "id"});
                String next = destination instanceof String ? (String) destination : extractVertexId(destination);
                if (next != null && allIds.contains(next) && visited.add(next)) {
                    queue.add(next);
                }
            }
        }
        return order;
    }

    public static List<String> dfs(CityGraph graph, String startId) {
        String start = normalizeAndValidate(graph, startId);
        Set<String> allIds = new LinkedHashSet<>(graph.getAllVertexIds());
        List<String> order = new ArrayList<>();
        Set<String> visited = new LinkedHashSet<>();
        dfsVisit(graph, start, allIds, visited, order);
        return order;
    }

    private static void dfsVisit(CityGraph graph, String current, Set<String> allIds,
                                 Set<String> visited, List<String> order) {
        visited.add(current);
        order.add(current);
        for (Object edge : getNeighborObjects(graph, current)) {
            Object destination = readObjectProperty(edge,
                    new String[]{"getTo", "getDestination", "getTarget", "getId"},
                    new String[]{"to", "destination", "target", "id"});
            String next = destination instanceof String ? (String) destination : extractVertexId(destination);
            if (next != null && allIds.contains(next) && visited.add(next)) {
                dfsVisit(graph, next, allIds, visited, order);
            }
        }
    }

    public static List<String> getUnreachableVertices(CityGraph graph, String startId) {
        Set<String> reachable = new LinkedHashSet<>(bfs(graph, startId));
        List<String> unreachable = new ArrayList<>();
        for (String id : graph.getAllVertexIds()) {
            if (!reachable.contains(id)) {
                unreachable.add(id);
            }
        }
        return unreachable;
    }

    private static String normalizeAndValidate(CityGraph graph, String vertexId) {
        if (vertexId == null || vertexId.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode vertex tidak boleh kosong.");
        }
        String normalized = vertexId.trim().toUpperCase();
        if (!graph.getAllVertexIds().contains(normalized)) {
            throw new IllegalArgumentException("Vertex awal tidak ditemukan: " + normalized);
        }
        return normalized;
    }
    public static class DijkstraResult {
        public final String startId;
        public final String targetId;
        public final double totalCost;
        public final List<String> path;
        public final Map<String, Double> allDistances;

        public DijkstraResult(String startId, String targetId, double totalCost,
                              List<String> path, Map<String, Double> allDistances) {
            this.startId = startId;
            this.targetId = targetId;
            this.totalCost = totalCost;
            this.path = path;
            this.allDistances = allDistances;
        }

        public boolean isReachable() {
            return totalCost < Double.POSITIVE_INFINITY && !path.isEmpty();
        }
    }

    private static class NodeState {
        final String vertexId;
        final double cost;

        NodeState(String vertexId, double cost) {
            this.vertexId = vertexId;
            this.cost = cost;
        }
    }

    private static Set<String> getAllVertexIds(CityGraph graph) {
        String[] methodNames = {"getAllVertexIds", "getVertexIds", "getAllVertices", "getVertices"};

        for (String methodName : methodNames) {
            try {
                Method method = graph.getClass().getMethod(methodName);
                Object result = method.invoke(graph);
                Set<String> ids = new LinkedHashSet<>();

                if (result instanceof Map<?, ?> map) {
                    for (Object key : map.keySet()) {
                        if (key instanceof String string) {
                            ids.add(string);
                        } else {
                            ids.add(extractVertexId(key));
                        }
                    }
                    return ids;
                }

                if (result instanceof Iterable<?> iterable) {
                    for (Object item : iterable) {
                        ids.add(item instanceof String ? (String) item : extractVertexId(item));
                    }
                    return ids;
                }

                if (result != null && result.getClass().isArray()) {
                    for (int i = 0; i < Array.getLength(result); i++) {
                        Object item = Array.get(result, i);
                        ids.add(item instanceof String ? (String) item : extractVertexId(item));
                    }
                    return ids;
                }
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Try the next supported CityGraph API name.
            }
        }

        throw new IllegalStateException("CityGraph tidak menyediakan daftar vertex yang dapat dibaca.");
    }

    private static String extractVertexId(Object vertex) {
        if (vertex == null) {
            return null;
        }

        for (String methodName : new String[]{"getId", "getVertexId"}) {
            try {
                Method method = vertex.getClass().getMethod(methodName);
                Object value = method.invoke(vertex);
                if (value != null) {
                    return value.toString();
                }
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Try field access below.
            }
        }

        for (String fieldName : new String[]{"id", "vertexId"}) {
            try {
                Field field = vertex.getClass().getField(fieldName);
                Object value = field.get(vertex);
                if (value != null) {
                    return value.toString();
                }
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Continue to the final fallback.
            }
        }

        return vertex.toString();
    }

    private static List<Object> getNeighborObjects(CityGraph graph, String vertexId) {
        List<Object> neighbors = new ArrayList<>();
        for (String methodName : new String[]{"getNeighbors", "getAdjacentEdges", "getEdges"}) {
            try {
                Method method = graph.getClass().getMethod(methodName, String.class);
                Object result = method.invoke(graph, vertexId);
                if (result == null) {
                    return neighbors;
                }
                if (result instanceof Iterable<?> iterable) {
                    for (Object item : iterable) {
                        neighbors.add(item);
                    }
                    return neighbors;
                }
                if (result.getClass().isArray()) {
                    for (int i = 0; i < Array.getLength(result); i++) {
                        neighbors.add(Array.get(result, i));
                    }
                    return neighbors;
                }
                if (result instanceof Map<?, ?> map) {
                    neighbors.addAll(map.values());
                    return neighbors;
                }
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Try the next supported CityGraph API name.
            }
        }
        return neighbors;
    }

    private static Object readObjectProperty(Object object, String[] methodNames, String[] fieldNames) {
        for (String methodName : methodNames) {
            try {
                Method method = object.getClass().getMethod(methodName);
                Object value = method.invoke(object);
                if (value != null) {
                    return value;
                }
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Try field access below.
            }
        }
        for (String fieldName : fieldNames) {
            try {
                Field field = object.getClass().getField(fieldName);
                return field.get(object);
            } catch (ReflectiveOperationException | SecurityException ignored) {
                // Continue with the next name.
            }
        }
        return null;
    }

    public static DijkstraResult dijkstra(CityGraph graph, String startId, String targetId, boolean useWeightW) {
        Set<String> allVertexIds = getAllVertexIds(graph);
        if (!allVertexIds.contains(startId)) {
            throw new IllegalArgumentException("Vertex awal tidak ditemukan: " + startId);
        }
        if (targetId != null && !allVertexIds.contains(targetId)) {
            throw new IllegalArgumentException("Vertex tujuan tidak ditemukan: " + targetId);
        }

        Map<String, Double> dist = new LinkedHashMap<>();
        Map<String, String> parent = new HashMap<>();
        Set<String> settled = new HashSet<>();

        for (String id : allVertexIds) {
            dist.put(id, Double.POSITIVE_INFINITY);
        }
        dist.put(startId, 0.0);

        PriorityQueue<NodeState> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.cost));
        pq.add(new NodeState(startId, 0.0));

        while (!pq.isEmpty()) {
            NodeState current = pq.poll();
            String u = current.vertexId;

            if (settled.contains(u) || Double.compare(current.cost, dist.get(u)) != 0) {
                continue;
            }
            settled.add(u);

            if (targetId != null && u.equals(targetId)) {
                break;
            }

            for (Object edge : getNeighborObjects(graph, u)) {
                if (edge == null) {
                    continue;
                }

                Object destination = readObjectProperty(edge,
                        new String[]{"getTo", "getDestination", "getTarget", "getVertexId", "getId", "getNeighborId"},
                        new String[]{"to", "destination", "target", "vertexId", "id", "neighborId"});
                String v = destination instanceof String ? (String) destination : extractVertexId(destination);
                if (v == null || settled.contains(v)) {
                    continue;
                }

                Object weightValue;
                if (useWeightW) {
                    weightValue = readObjectProperty(edge,
                            new String[]{"getWeightW", "getWeight", "getCost"},
                            new String[]{"weightW", "weight", "cost"});
                } else {
                    weightValue = readObjectProperty(edge,
                            new String[]{"getDistance", "getCost", "getWeight"},
                            new String[]{"distance", "cost", "weight"});
                }

                double edgeCost;
                try {
                    edgeCost = Double.parseDouble(String.valueOf(weightValue));
                } catch (NumberFormatException | NullPointerException ex) {
                    throw new IllegalArgumentException("Bobot edge tidak ditemukan pada edge: " + u + " -> " + v);
                }
                if (Double.isNaN(edgeCost) || edgeCost < 0) {
                    throw new IllegalArgumentException("Bobot edge tidak boleh negatif atau NaN pada edge: " + u + " -> " + v);
                }

                if (!dist.containsKey(v)) {
                    dist.put(v, Double.POSITIVE_INFINITY);
                }

                double newDist = dist.get(u) + edgeCost;
                if (newDist < dist.get(v)) {
                    dist.put(v, newDist);
                    parent.put(v, u);
                    pq.add(new NodeState(v, newDist));
                }
            }
        }

        List<String> path = new ArrayList<>();
        double finalCost = Double.POSITIVE_INFINITY;

        if (targetId != null) {
            finalCost = dist.get(targetId);
            if (finalCost < Double.POSITIVE_INFINITY) {
                for (String at = targetId; at != null; at = parent.get(at)) {
                    path.add(at);
                }
                Collections.reverse(path);
            }
        }

        return new DijkstraResult(startId, targetId, finalCost, path, dist);
    }

    public static class MstEdge {
        public final String from;
        public final String to;
        public final double weightW;

        public MstEdge(String from, String to, double weightW) {
            this.from = from;
            this.to = to;
            this.weightW = weightW;
        }
    }

    public static class MstResult {
        public final List<MstEdge> edges;
        public final double totalWeightW;
        public final boolean isConnected;

        public MstResult(List<MstEdge> edges, double totalWeightW, boolean isConnected) {
            this.edges = edges;
            this.totalWeightW = totalWeightW;
            this.isConnected = isConnected;
        }
    }

    private static class PrimEdge implements Comparable<PrimEdge> {
        final String from;
        final String to;
        final double weight;

        PrimEdge(String from, String to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        @Override
        public int compareTo(PrimEdge other) {
            return Double.compare(this.weight, other.weight);
        }
    }

    public static MstResult primMstOnTargets(CityGraph graph, List<String> targetIds) {
        if (targetIds == null || targetIds.isEmpty()) {
            throw new IllegalArgumentException("Daftar vertex tujuan kosong.");
        }
        Set<String> allVertexIds = getAllVertexIds(graph);
        for (String id : targetIds) {
            if (!allVertexIds.contains(id)) {
                throw new IllegalArgumentException("Vertex tujuan tidak ditemukan: " + id);
            }
        }

        int n = targetIds.size();
        Map<String, Map<String, Double>> minCostMatrix = new LinkedHashMap<>();

        for (String origin : targetIds) {
            DijkstraResult res = dijkstra(graph, origin, null, true);
            Map<String, Double> row = new LinkedHashMap<>();
            for (String dest : targetIds) {
                if (!origin.equals(dest)) {
                    row.put(dest, res.allDistances.getOrDefault(dest, Double.POSITIVE_INFINITY));
                }
            }
            minCostMatrix.put(origin, row);
        }

        Set<String> visited = new HashSet<>();
        PriorityQueue<PrimEdge> pq = new PriorityQueue<>();
        List<MstEdge> mstEdges = new ArrayList<>();
        double totalWeight = 0.0;

        String start = targetIds.get(0);
        visited.add(start);
        for (String next : targetIds) {
            if (!next.equals(start)) {
                double w = minCostMatrix.get(start).get(next);
                if (w < Double.POSITIVE_INFINITY) {
                    pq.add(new PrimEdge(start, next, w));
                }
            }
        }

        while (!pq.isEmpty() && visited.size() < n) {
            PrimEdge current = pq.poll();
            if (visited.contains(current.to)) {
                continue;
            }
            visited.add(current.to);
            mstEdges.add(new MstEdge(current.from, current.to, current.weight));
            totalWeight += current.weight;

            for (String next : targetIds) {
                if (!visited.contains(next)) {
                    double w = minCostMatrix.get(current.to).get(next);
                    if (w < Double.POSITIVE_INFINITY) {
                        pq.add(new PrimEdge(current.to, next, w));
                    }
                }
            }
        }

        boolean connected = (visited.size() == n);
        return new MstResult(mstEdges, totalWeight, connected);
    }
}
