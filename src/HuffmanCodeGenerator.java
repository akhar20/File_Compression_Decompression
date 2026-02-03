import java.util.HashMap;
import java.util.Map;

public class HuffmanCodeGenerator {

    public static Map<Byte, String> generateCodes(HuffmanNode root) {
        Map<Byte, String> codeMap = new HashMap<>();
        if (root != null) {
            walk(root, "", codeMap);
        }
        return codeMap;
    }

    private static void walk(HuffmanNode node, String path, Map<Byte, String> map) {
        if (node.isLeaf()) {
            map.put(node.data, path);
            return;
        }

        if (node.left != null) walk(node.left, path + "0", map);
        if (node.right != null) walk(node.right, path + "1", map);
    }
}