import java.util.ArrayList;
import java.util.List;

public class HtmlExporter implements Document.Visitor {
    List<String> blocks = new ArrayList<>();

    public void visit(Heading h) {
        blocks.add("<h" + h.getLevel() + ">" + h.getText() + "</h" + h.getLevel() + ">");
    }

    public void visit(Paragraph p) {
        blocks.add("<p>" + p.getText() + "</p>");
    }

    public void visit(Image i) {
        blocks.add("<img src=\"" + i.getUrl() + "\" alt=\"" + i.getAltText() + "\">");
    }

    public void visit(BulletList list) {
        String html = "<ul>\n";
        for (String item : list.getItems()) {
            html = html + "  <li>" + item + "</li>\n";
        }
        blocks.add(html + "</ul>");
    }
}
