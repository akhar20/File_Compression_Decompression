import java.io.*;
import java.util.ArrayList;

public class HuffmanDecompressor {

    public static void decompress(String inputPath, String outputPath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(inputPath));
             OutputStream os = new BufferedOutputStream(new FileOutputStream(outputPath))) {

            ArrayList<Integer> frequencies = (ArrayList<Integer>) ois.readObject();

            long originalSize = ois.readLong();

            HuffmanNode root = HuffmanTreeBuilder.buildTree(frequencies);

            HuffmanNode current = root;
            long bytesWritten = 0;

            while (bytesWritten < originalSize) {
                int b = ois.read();
                if (b == -1) break;

                for (int i = 7; i >= 0; i--) {
                    int bit = (b >> i) & 1;

                    if (bit == 0) {
                        current = current.left;
                    } else {
                        current = current.right;
                    }

                    if (current.isLeaf()) {
                        os.write(current.data);
                        bytesWritten++;
                        current = root;

                        if (bytesWritten == originalSize) break;
                    }
                }
            }
        }
    }
}