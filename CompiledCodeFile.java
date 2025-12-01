import java.util.ArrayList;

public class CompiledCodeFile extends BinaryFile implements Executable {
    CompiledCodeFile(String name, ArrayList<Integer> content) {
        super(name, content);
    }

    @Override
    public void exec() {
        Processor.exec(((BinaryContent) getContent()).getList());
    }
}
