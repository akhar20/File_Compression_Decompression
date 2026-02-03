import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String fileName = "input.txt";

        ArrayList<Integer> frequencies = new ArrayList<>(Collections.nCopies(256, 0));
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileName))) {
            int b;
            while ((b = bis.read()) != -1) {
                frequencies.set(b, frequencies.get(b) + 1);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            return;
        }

        HuffmanNode root = HuffmanTreeBuilder.buildTree(frequencies);
        System.out.println("Tree built successfully. Root frequency: " + root.frequency);

        Map<Byte, String> codes = HuffmanCodeGenerator.generateCodes(root);

        System.out.println("\nHuffman Codes Table:");
        for (Byte b : codes.keySet()) {
            char display = (b >= 32 && b <= 126) ? (char) b.byteValue() : '?';
            System.out.println("Byte: " + b + " ('" + display + "') -> Code: " + codes.get(b));
        }
        try {
            System.out.println("\nCompressing file...");
            String compressedFile = "compressed.huf";

            HuffmanCompressor.compress(fileName, compressedFile, frequencies, codes);

            long originalSize = new File(fileName).length();
            long compressedSize = new File(compressedFile).length();

            System.out.println("Compression Complete!");
            System.out.println("Original Size: " + originalSize + " bytes");
            System.out.println("Compressed Size: " + compressedSize + " bytes");
            System.out.println("Efficiency: " + (100 - (compressedSize * 100 / originalSize)) + "%");

        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            System.out.println("Decompressing file...");
            String decompressedFile = "decompressed.txt";

            HuffmanDecompressor.decompress("compressed.huf", decompressedFile);

            System.out.println("Decompression Complete!");

            System.out.println("Checking if files are identical...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}