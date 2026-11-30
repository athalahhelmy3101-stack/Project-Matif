public class Vertex {
    public final String id;
    public final String name;
    public final boolean isTarget;

    public Vertex(String id, String name, boolean isTarget) {
        this.id = id;
        this.name = name;
        this.isTarget = isTarget;
    }

    public String getId() {
        return id;
    }
}