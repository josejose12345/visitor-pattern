public class Image implements Document.Element {
    private final String url;
    private final String altText;

    public Image(String url, String altText) {
        this.url = url;
        this.altText = altText;
    }

    public String getUrl() { return url; }
    public String getAltText() { return altText; }

    public void accept(Document.Visitor visitor) {
        visitor.visit(this);
    }
}
