public class Heading implements Document.Element {
    private final String text;
    private final int level;

    public Heading(String text, int level) {
        this.text = text;
        this.level = level;
    }

    public String getText() { return text; }
    public int getLevel() { return level; }

    public void accept(Document.Visitor visitor) {
        visitor.visit(this);
    }
}
