public class Paragraph implements Document.Element {
    private final String text;

    public Paragraph(String text) {
        this.text = text;
    }

    public String getText() { return text; }

    public void accept(Document.Visitor visitor) {
        visitor.visit(this);
    }
}
