
public class SemarangAirportGraph {
    public static class Vertex {
        public final int id;
        public final String code;
        public final String name;
        public final String type;
        public final double lat;
        public final double lon;
        public final boolean onFastestCorridor;

        public Vertex(int id, String code, String name, String type,
                      double lat, double lon, boolean onFastestCorridor) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.type = type;
            this.lat = lat;
            this.lon = lon;
            this.onFastestCorridor = onFastestCorridor;
        }
    }

    public static class Edge {
        public final int from;
        public final int to;
        public final double distanceKm;
        public final double density;
        public final double weight;
        public final boolean isFastestRoute;

        public Edge(int from, int to, double distanceKm, double density, boolean isFastestRoute) {
            this.from = from;
            this.to = to;
            this.distanceKm = distanceKm;
            this.density = density;
            this.weight = Math.round(distanceKm * (1.0 + 2.0 * density) * 100.0) / 100.0;
            this.isFastestRoute = isFastestRoute;
        }
    }

    public static final Vertex[] VERTICES = {
        new Vertex(0,  "V00", "Ahmad Yani Airport",       "TARGET",       -6.9714, 110.3741, true),
        new Vertex(1,  "V01", "Bundaran Kalibanteng",     "MAJOR_HUB",    -6.9839, 110.3822, false),
        new Vertex(2,  "V02", "Krapyak",                  "MAJOR_HUB",    -6.9886, 110.3653, false),
        new Vertex(3,  "V03", "Tugu Muda",                "MAJOR_HUB",    -6.9844, 110.4092, false),
        new Vertex(4,  "V04", "Simpang Lima",             "MAJOR_HUB",    -6.9903, 110.4228, true),
        new Vertex(5,  "V05", "Kota Lama",                "MAJOR_HUB",    -6.9683, 110.4281, true),
        new Vertex(6,  "V06", "Karangayu",                "INTERSECTION", -6.9815, 110.3910, false),
        new Vertex(7,  "V07", "Siliwangi",                "INTERSECTION", -6.9822, 110.3985, false),
        new Vertex(8,  "V08", "Madukoro",                 "INTERSECTION", -6.9735, 110.3935, false),
        new Vertex(9,  "V09", "Mangkang",                 "INTERSECTION", -6.9742, 110.3015, true),
        new Vertex(10, "V10", "Jrakah",                   "INTERSECTION", -6.9862, 110.3512, true),
        new Vertex(11, "V11", "Ngaliyan",                 "INTERSECTION", -6.9995, 110.3472, false),
        new Vertex(12, "V12", "BSB City",                 "INTERSECTION", -7.0265, 110.3342, false),
        new Vertex(13, "V13", "Mijen",                    "INTERSECTION", -7.0585, 110.3125, false),
        new Vertex(14, "V14", "Simpang Sekaran",          "INTERSECTION", -7.0505, 110.3925, false),
        new Vertex(15, "V15", "Sampangan",                "INTERSECTION", -7.0145, 110.3955, false),
        new Vertex(16, "V16", "Kariadi",                  "INTERSECTION", -6.9942, 110.4075, true),
        new Vertex(17, "V17", "Bergota / Dr. Sutomo",     "INTERSECTION", -6.9920, 110.4110, false),
        new Vertex(18, "V18", "Jatingaleh",               "INTERSECTION", -7.0325, 110.4152, true),
        new Vertex(19, "V19", "Simpang Ngesrep",          "INTERSECTION", -7.0532, 110.4328, true),
        new Vertex(20, "V20", "Banyumanik",               "INTERSECTION", -7.0655, 110.4295, false),
        new Vertex(21, "V21", "Sigar Bencah",             "INTERSECTION", -7.0420, 110.4565, false),
        new Vertex(22, "V22", "Kedungmundu",              "INTERSECTION", -7.0185, 110.4635, false),
        new Vertex(23, "V23", "Fatmawati",                "INTERSECTION", -7.0085, 110.4685, false),
        new Vertex(24, "V24", "Pedurungan",               "INTERSECTION", -7.0015, 110.4855, true),
        new Vertex(25, "V25", "Gayamsari",                "INTERSECTION", -6.9965, 110.4485, false),
        new Vertex(26, "V26", "Kaligawe",                 "INTERSECTION", -6.9585, 110.4565, false),
        new Vertex(27, "V27", "Genuk",                    "INTERSECTION", -6.9545, 110.4815, false),
        new Vertex(28, "V28", "Simpang Pandanaran",       "INTERSECTION", -6.9882, 110.4150, false),
        new Vertex(29, "V29", "Simpang Pamularsih",       "INTERSECTION", -6.9935, 110.3910, true),
        new Vertex(30, "V30", "Gerbang Tol Krapyak",      "INTERSECTION", -6.9875, 110.3612, true),
        new Vertex(31, "V31", "Simpang PRPP / Anjasmoro", "INTERSECTION", -6.9665, 110.3865, false),
        new Vertex(32, "V32", "Simpang Tawang",           "INTERSECTION", -6.9648, 110.4278, false),
        new Vertex(33, "V33", "Gerbang Tol Jatingaleh",   "INTERSECTION", -7.0380, 110.4180, false),
        new Vertex(34, "V34", "Simpang Jangli",           "INTERSECTION", -7.0310, 110.4420, false),
        new Vertex(35, "V35", "Arteri Soekarno-Hatta",    "INTERSECTION", -6.9765, 110.4510, false),
        new Vertex(36, "V36", "Simpang Manyaran",         "INTERSECTION", -6.9990, 110.3765, false),
        new Vertex(37, "V37", "Simpang Peterongan",       "INTERSECTION", -6.9985, 110.4320, false),
        new Vertex(38, "V38", "Simpang Pengapon",         "INTERSECTION", -6.9685, 110.4385, false),
        new Vertex(39, "V39", "Gerbang Tol Banyumanik",   "INTERSECTION", -7.0715, 110.4185, true),
        new Vertex(40, "V40", "Simpang Ketileng",         "INTERSECTION", -7.0245, 110.4745, false),
        new Vertex(41, "V41", "Simpang Tambakaji",        "INTERSECTION", -6.9895, 110.3380, false)
    };

    // Semua jarak (distanceKm) telah diselaraskan persis dengan tabel laporan
    public static final Edge[] EDGES = {
        // Fastest West Corridor (V09 -> V10 -> V30 -> V29 -> V00)
        new Edge(9,  10, 7.00, 0.22, true),
        new Edge(10, 30, 1.40, 0.28, true),
        new Edge(30, 29, 4.19, 0.25, true),
        new Edge(29, 0,  3.89, 0.30, true),
        // Fastest South Corridor (V39 -> V19 -> V18 -> V16 -> V00)
        new Edge(39, 19, 3.19, 0.24, true),
        new Edge(19, 18, 3.79, 0.32, true),
        new Edge(18, 16, 5.38, 0.35, true),
        new Edge(16, 0,  5.59, 0.30, true),
        // Fastest East Corridor (V24 -> V05 -> V04 -> V00)
        new Edge(24, 5,  9.17, 0.28, true),
        new Edge(5,  4,  3.19, 0.34, true),
        new Edge(4,  0,  7.21, 0.32, true),
        // Alternative & Arterial Routes
        new Edge(30, 2,  0.60, 0.38, false),
        new Edge(2,  29, 3.58, 0.42, false),
        new Edge(2,  0,  2.70, 0.68, false),
        new Edge(30, 8,  4.86, 0.36, false),
        new Edge(8,  31, 1.32, 0.28, false),
        new Edge(31, 5,  5.70, 0.40, false),
        new Edge(1,  0,  2.10, 0.72, false),
        new Edge(3,  0,  5.21, 0.58, false),
        new Edge(3,  1,  3.67, 0.52, false),
        new Edge(1,  4,  5.67, 0.55, false),
        new Edge(28, 0,  6.06, 0.54, false),
        new Edge(16, 28, 1.33, 0.48, false),
        new Edge(10, 11, 1.98, 0.35, false),
        new Edge(11, 30, 2.53, 0.32, false),
        new Edge(11, 12, 4.19, 0.25, false),
        new Edge(12, 13, 5.36, 0.20, false),
        new Edge(30, 15, 6.09, 0.45, false),
        new Edge(15, 18, 3.78, 0.44, false),
        new Edge(19, 20, 1.73, 0.38, false),
        new Edge(20, 34, 5.10, 0.34, false),
        new Edge(34, 21, 2.58, 0.26, false),
        new Edge(21, 27, 12.64, 0.30, false),
        new Edge(26, 27, 3.41, 0.46, false),
        new Edge(25, 26, 5.35, 0.45, false),
        new Edge(24, 25, 5.19, 0.42, false),
        new Edge(23, 24, 2.52, 0.36, false),
        new Edge(22, 23, 1.55, 0.32, false),
        new Edge(21, 40, 3.45, 0.28, false),
        new Edge(40, 23, 2.37, 0.30, false),
        new Edge(5,  35, 3.39, 0.56, false)
    };
}
/*
```[cite: 7]

---


import java.util.*;

public class MainApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CityGraph graph = new CityGraph();

        // Daftar 11 simpul MST: V00 (Pusat/Airport) + 10 lokasi tujuan utama
        List<String> targetIds = Arrays.asList(
            "V00", "V01", "V02", "V03", "V04", "V05",
            "V09", "V13", "V24", "V27", "V39"
        );
        Set<String> targetSet = new HashSet<>(targetIds);

        // Memuat data ke Adjacency List (CityGraph)
        for (SemarangAirportGraph.Vertex v : SemarangAirportGraph.VERTICES) {
            graph.addVertex(new Vertex(v.code, v.name, targetSet.contains(v.code)));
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
                    case "1":
                        printGraphTables(graph);
                        break;

                    case "2":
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
                        break;

                    case "3":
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
                        break;

                    case "4":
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
                        break;

                    case "0":
                        running = false;
                        System.out.println("Program selesai.");
                        break;

                    default:
                        System.out.println("Pilihan menu tidak valid.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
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
```[cite: 2, 3, 7]

---

### Cek Setelah Menempelkan Kode

Coba jalankan `MainApp.java` sekarang dan uji keempat menunya (Menu 1 sampai Menu 4). Kalau muncul *error* kompilasi atau ada hasil yang ingin dicocokkan untuk bahan laporan PDF, kirimkan saja *output* atau *screenshot*-nya ke sini!
*/
