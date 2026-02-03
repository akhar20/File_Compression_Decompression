import java.util.PriorityQueue;
import java.util.ArrayList;

public class HuffmanTreeBuilder {

    public static HuffmanNode buildTree(ArrayList<Integer> frequencies) {
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();

        for (int i = 0; i < frequencies.size(); i++) {
            int freq = frequencies.get(i);
            if (freq > 0) {
                pq.add(new HuffmanNode((byte) i, freq));
            }
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            HuffmanNode parent = new HuffmanNode(left.frequency + right.frequency, left, right);
            pq.add(parent);
        }

        return pq.poll();
    }
}