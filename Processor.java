import java.util.ArrayList;

public class Processor {
    public static void exec(ArrayList<Integer> machineCode) {
        System.out.print("[Processor] Exécution du code compilé : ");
        for (Integer x : machineCode) {
            System.out.print(x + " ");
        }
        System.out.println();
        System.out.println("Programme exécuté (simulé).");
    }
}
