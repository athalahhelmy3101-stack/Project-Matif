import java.util.*;

public class MainApp {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        CityGraph graph = new CityGraph();

        // Daftar 11 simpul MST: V00 (Pusat/Airport) + 10 lokasi tujuan utama
        List<String> targetIds = Arrays.asList(
            "V00", "V01", "V02", "V03", "V04", "V05",
            "V09", "V13", "V24", "V27", "V39"
        );
        Set<String> targetSet = new HashSet<>(targetIds);

        // Memuat data ke Adjacency List (CityGraph)
        for (SemarangAirportGraph.Vertex v : SemarangAirportGraph.VERTICES) {
            graph.addVertex(v.code, v.name, targetSet.contains(v.code));
        }

        for (SemarangAirportGraph.Edge e : SemarangAirportGraph.EDGES) {
            String fromCode = SemarangAirportGraph.VERTICES[e.from].code;
            String toCode = SemarangAirportGraph.VERTICES[e.to].code;
            graph.addUndirectedEdge(fromCode, toCode, e.distanceKm, e.density);
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=======================================================");
            System.out.println("  SMART CITY ROUTE OPTIMIZATION - KOTA SEMARANG");
            System.out.println("=======================================================");
            System.out.println("1. Tampilkan Tabel Daftar Vertex & Edge");
            System.out.println("2. Jalankan BFS & DFS (Traversal & Keterhubungan)");
            System.out.println("3. Jalankan Dijkstra (Bandingkan Jarak D vs Biaya W)");
            System.out.println("4. Jalankan MST (11 Simpul Tujuan - Bobot W)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> printGraphTables(graph);

                    case "2" -> {
                        System.out.print("Masukkan kode vertex awal (default V00): ");
                        String startInput = scanner.nextLine().trim().toUpperCase();
                        String startId = startInput.isEmpty() ? "V00" : startInput;

                        List<String> bfsOrder = GraphAlgoritma.bfs(graph, startId);
                        List<String> dfsOrder = GraphAlgoritma.dfs(graph, startId);
                        List<String> unreachable = GraphAlgoritma.getUnreachableVertices(graph, startId);

                        System.out.println("\n--- HASIL TRAVERSAL DARI " + startId + " ---");
                        System.out.println("Jumlah vertex terjangkau : " + bfsOrder.size() + " dari " + graph.getAllVertexIds().size());
                        System.out.println("Urutan BFS               : " + bfsOrder);
                        System.out.println("Urutan DFS               : " + dfsOrder);
                        System.out.println("Vertex terisolasi/putus  : " + (unreachable.isEmpty() ? "Tidak ada" : unreachable));
                    }

                    case "3" -> {
                        System.out.print("Masukkan vertex asal (default V00): ");
                        String fromInput = scanner.nextLine().trim().toUpperCase();
                        String fromId = fromInput.isEmpty() ? "V00" : fromInput;

                        System.out.print("Masukkan vertex tujuan (misal V13 / V27 / V39): ");
                        String toId = scanner.nextLine().trim().toUpperCase();

                        GraphAlgoritma.DijkstraResult byD = GraphAlgoritma.dijkstra(graph, fromId, toId, false);
                        GraphAlgoritma.DijkstraResult byW = GraphAlgoritma.dijkstra(graph, fromId, toId, true);

                        System.out.println("\n--- HASIL DIJKSTRA (" + fromId + " -> " + toId + ") ---");
                        if (!byD.isReachable()) {
                            System.out.println("Tidak ada lintasan yang menghubungkan " + fromId + " dan " + toId + ".");
                        } else {
                            System.out.println("[1] Berdasarkan Jarak (D):");
                            System.out.println("    Rute        : " + String.join(" -> ", byD.path));
                            System.out.printf("    Total Jarak : %.2f km%n", byD.totalCost);

                            System.out.println("[2] Berdasarkan Biaya Gabungan (W):");
                            System.out.println("    Rute        : " + String.join(" -> ", byW.path));
                            System.out.printf("    Total Biaya : %.2f%n", byW.totalCost);
                        }
                    }

                    case "4" -> {
                        System.out.println("\n--- MINIMUM SPANNING TREE (11 SIMPUL TUJUAN) ---");
                        System.out.println("Simpul MST: " + targetIds);
                        GraphAlgoritma.MstResult mst = GraphAlgoritma.primMstOnTargets(graph, targetIds);
                        if (!mst.isConnected) {
                            System.out.println("Peringatan: Tidak semua simpul tujuan terhubung!");
                        }
                        System.out.println("Daftar Edge MST Terpilih (" + mst.edges.size() + " edge):");
                        int idx = 1;
                        for (GraphAlgoritma.MstEdge e : mst.edges) {
                            String nameFrom = graph.getVertex(e.from).name;
                            String nameTo = graph.getVertex(e.to).name;
                            System.out.printf("%2d. %s (%s) -- %s (%s) | W = %.2f%n",
                                idx++, e.from, nameFrom, e.to, nameTo, e.weightW);
                        }
                        System.out.printf("Total Bobot MST (W): %.2f%n", mst.totalWeightW);
                    }

                    case "0" -> {
                        running = false;
                        System.out.println("Program selesai.");
                    }

                    default -> System.out.println("Pilihan menu tidak valid.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        }
    }

    private static void printGraphTables(CityGraph graph) {
        System.out.println("\n--- DAFTAR VERTEX (" + graph.getAllVertexIds().size() + " Simpul) ---");
        System.out.printf("%-6s | %-28s | %-10s%n", "Kode", "Nama Lokasi", "Status");
        System.out.println("----------------------------------------------------");
        for (String id : graph.getAllVertexIds()) {
            Vertex v = graph.getVertex(id);
            System.out.printf("%-6s | %-28s | %-10s%n",
                v.id, v.name, v.isTarget ? "TARGET/MST" : "Persimpangan");
        }

        System.out.println("\n--- DAFTAR EDGE (Ruas Jalan Tak Berarah) ---");
        System.out.printf("%-6s | %-6s | %-10s | %-10s | %-10s%n",
            "Asal", "Tujuan", "Jarak (D)", "Padat (C)", "Bobot (W)");
        System.out.println("--------------------------------------------------------");
        Set<String> printed = new HashSet<>();
        for (String id : graph.getAllVertexIds()) {
            for (Edge e : graph.getNeighbors(id)) {
                String pairKey = e.from.compareTo(e.to) < 0
                    ? e.from + "-" + e.to
                    : e.to + "-" + e.from;
                if (!printed.contains(pairKey)) {
                    printed.add(pairKey);
                    System.out.printf("%-6s | %-6s | %7.2f km | %10.2f | %10.2f%n",
                        e.from, e.to, e.distance, e.congestion, e.weightW);
                }
            }
        }
    }
}

