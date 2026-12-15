import java.util.ArrayList;
import java.util.List;

public class Document {
    public interface Element {
        void accept(Visitor visitor);
    }

    public interface Visitor {
        void visit(Heading heading);
        void visit(Paragraph paragraph);
        void visit(Image image);
        void visit(BulletList list);
    }

    private final List<Element> elements = new ArrayList<>();

    public void add(Element element) {
        elements.add(element);
    }

    public void accept(Visitor visitor) {
        for (Element element : elements) {
            element.accept(visitor);
        }
    }
}
