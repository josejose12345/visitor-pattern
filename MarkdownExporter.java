import java.util.ArrayList;
import java.util.List;

public class MarkdownExporter implements Document.Visitor {
    List<String> blocks = new ArrayList<>();

    public void visit(Heading h) {
        blocks.add("#".repeat(h.getLevel()) + " " + h.getText());
    }

    public void visit(Paragraph p) {
        blocks.add(p.getText());
    }

    public void visit(Image i) {
        blocks.add("![" + i.getAltText() + "](" + i.getUrl() + ")");
    }

    public void visit(BulletList list) {
        List<String> lines = new ArrayList<>();
        for (String item : list.getItems()) {
            lines.add("- " + item);
        }
        if (!lines.isEmpty()) {
            blocks.add(String.join("\n", lines));
        }
    }
}
