import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class DocumentExporterTest {

    private static String html(Document doc) {
        HtmlExporter e = new HtmlExporter();
        doc.accept(e);
        return String.join("\n", e.blocks);
    }

    private static String markdown(Document doc) {
        MarkdownExporter e = new MarkdownExporter();
        doc.accept(e);
        return String.join("\n\n", e.blocks);
    }

    private static Document doc(Document.Element... elements) {
        Document d = new Document();
        for (Document.Element e : elements) d.add(e);
        return d;
    }

    private static Document sample() {
        return doc(
                new Heading("Design Patterns", 1),
                new Paragraph("Design patterns provide reusable solutions."),
                new Heading("Available patterns", 2),
                new BulletList(List.of("Observer", "Visitor", "Strategy")),
                new Image("diagram.png", "Class diagram"));
    }

    @Test
    void heading() {
        assertEquals("<h1>A</h1>\n<h6>B</h6>", html(doc(new Heading("A", 1), new Heading("B", 6))));
        assertEquals("# A\n\n###### B", markdown(doc(new Heading("A", 1), new Heading("B", 6))));
    }

    @Test
    void paragraph() {
        assertEquals("<p>Hi</p>", html(doc(new Paragraph("Hi"))));
        assertEquals("Hi", markdown(doc(new Paragraph("Hi"))));
    }

    @Test
    void image() {
        assertEquals("<img src=\"a.png\" alt=\"Alt\">", html(doc(new Image("a.png", "Alt"))));
        assertEquals("![Alt](a.png)", markdown(doc(new Image("a.png", "Alt"))));
    }

    @Test
    void bulletList() {
        Document d = doc(new BulletList(List.of("One", "Two")));
        assertEquals("<ul>\n  <li>One</li>\n  <li>Two</li>\n</ul>", html(d));
        assertEquals("- One\n- Two", markdown(d));
    }

    @Test
    void emptyBulletList() {
        Document d = doc(new BulletList(List.of()));
        assertEquals("<ul>\n</ul>", html(d));
        assertEquals("", markdown(d));
    }

    @Test
    void completeDocument() {
        assertEquals("<h1>Design Patterns</h1>\n"
                + "<p>Design patterns provide reusable solutions.</p>\n"
                + "<h2>Available patterns</h2>\n"
                + "<ul>\n  <li>Observer</li>\n  <li>Visitor</li>\n  <li>Strategy</li>\n</ul>\n"
                + "<img src=\"diagram.png\" alt=\"Class diagram\">", html(sample()));
        assertEquals("# Design Patterns\n\n"
                + "Design patterns provide reusable solutions.\n\n"
                + "## Available patterns\n\n"
                + "- Observer\n- Visitor\n- Strategy\n\n"
                + "![Class diagram](diagram.png)", markdown(sample()));
    }

    @Test
    void emptyDocument() {
        assertEquals("", html(new Document()));
        assertEquals("", markdown(new Document()));
    }

    @Test
    void repeatedAndInterleavedExportsAreIdentical() {
        Document d = sample();
        String h = html(d);
        String m = markdown(d);
        assertEquals(h, html(d));
        assertEquals(m, markdown(d));
    }
}
