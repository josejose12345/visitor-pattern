import java.util.List;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        document.add(new Heading("Design Patterns", 1));
        document.add(new Paragraph("Design patterns provide reusable solutions."));
        document.add(new Heading("Available patterns", 2));
        document.add(new BulletList(List.of("Observer", "Visitor", "Strategy")));
        document.add(new Image("diagram.png", "Class diagram"));

        HtmlExporter html = new HtmlExporter();
        document.accept(html);
        System.out.println(String.join("\n", html.blocks));
        System.out.println();

        MarkdownExporter markdown = new MarkdownExporter();
        document.accept(markdown);
        System.out.println(String.join("\n\n", markdown.blocks));
    }
}
