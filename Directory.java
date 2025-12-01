import java.util.ArrayList;

public class Directory {

    private ArrayList<File> files = new ArrayList<File>();
    private ArrayList<Executable> executableFiles = new ArrayList<Executable>();

    void add(File file) {
        files.add(file);
        if (file instanceof Executable) {
            executableFiles.add((Executable) file);
        }
    }

    void listFiles() {
        for (File file : files) {
            System.out.println(file.getName());
        }
    }

    void listContents() {
        for (File file : files) {
            System.out.println(file.getContent().asString());
        }
    }

    void execFiles() {
        for (Executable execFile : executableFiles) {
            execFile.exec();
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(12);
        list.add(5);
        BinaryFile binaryFile = new BinaryFile("f.bin", list);
        CompiledCodeFile executableFile = new CompiledCodeFile("f.exe", list);
        TextFile textFile = new TextFile("abc.txt", "Bonjour");
        ScriptFile scriptFile = new ScriptFile("lsdate", "ls ; date");
        Directory directory = new Directory();
        directory.add(binaryFile);
        directory.add(executableFile);
        directory.add(textFile);
        directory.add(scriptFile);
        directory.listFiles();
        directory.listContents();
        directory.execFiles();
    }
}
