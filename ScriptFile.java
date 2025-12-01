public class ScriptFile extends TextFile implements Executable {
    public ScriptFile(String name, String content) {
        super(name, content);
    }

    @Override
    public void exec() {
        Shell.exec(((TextContent) getContent()).getText());
    }
}
