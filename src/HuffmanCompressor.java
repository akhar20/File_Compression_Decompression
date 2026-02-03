import java.io.*;
import java.util.*;

public class HuffmanCompressor {

    public static void compress(String inputPath, String outputPath, ArrayList<Integer> frequencies, Map<Byte, String> codes) throws IOException {

        try (InputStream is = new BufferedInputStream(new FileInputStream(inputPath));
             ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(outputPath))) {

            oos.writeObject(frequencies);

            File file = new File(inputPath);
            oos.writeLong(file.length());

            int currentByte = 0;
            int bitCount = 0;

            int b;
            while ((b = is.read()) != -1) {
                String code = codes.get((byte) b);

                for (char bit : code.toCharArray()) {
                    currentByte = (currentByte << 1) | (bit == '1' ? 1 : 0);
                    bitCount++;

                    if (bitCount == 8) {
                        oos.write(currentByte);
                        currentByte = 0;
                        bitCount = 0;
                    }
                }
            }

            if (bitCount > 0) {
                currentByte = currentByte << (8 - bitCount);
                oos.write(currentByte);
            }
        }
    }
}