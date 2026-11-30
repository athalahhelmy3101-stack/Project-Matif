public class Edge {
    public final String from;
    public final String to;
    public final double distance;
    public final double congestion;
    public final double weightW;

    public Edge(String from, String to, double distance, double congestion) {
        this.from = from;
        this.to = to;
        this.distance = distance;
        this.congestion = congestion;
        this.weightW = Math.round(distance * (1.0 + 2.0 * congestion) * 100.0) / 100.0;
    }

    public String getTo() {
        return to;
    }

    public double getDistance() {
        return distance;
    }

    public double getWeightW() {
        return weightW;
    }
}
