import java.util.ArrayList;

public class BinaryContent implements FileContent {
    private final ArrayList<Integer> list;

    public BinaryContent(ArrayList<Integer> list) {
        this.list = list;
    }

    public ArrayList<Integer> getList() {
        return list;
    }

    @Override
    public String asString() {
        String string = "";
        for (Integer x : list)
            string = string + x + ",";
        return string;
    }

}
