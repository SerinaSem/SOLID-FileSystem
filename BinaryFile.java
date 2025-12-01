import java.util.ArrayList ;

public class BinaryFile extends File {
    BinaryFile ( String name , ArrayList < Integer > content ) { super ( name , new BinaryContent ( content )); }
}
