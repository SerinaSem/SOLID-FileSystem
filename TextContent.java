public class TextContent implements FileContent {
    private String text;

    public TextContent(String text) {
        this.text = text;
    }

    @Override
    public String asString() {
        return text;
    }

    public String getText() {
        return text;
    }
}
