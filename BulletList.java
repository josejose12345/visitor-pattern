import java.util.List;

public class BulletList implements Document.Element {
    private final List<String> items;

    public BulletList(List<String> items) {
        this.items = List.copyOf(items);
    }

    public List<String> getItems() { return items; }

    public void accept(Document.Visitor visitor) {
        visitor.visit(this);
    }
}
