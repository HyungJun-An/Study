import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st;
        Node[] nodes = new Node[N];
        for(int i=0; i< N; i++) {
            st = new StringTokenizer(br.readLine());
            nodes[i] = new Node(
              Integer.parseInt(st.nextToken()),
              Integer.parseInt(st.nextToken())
            );
        }
        Arrays.sort(nodes);
        int count =0, lastEnd =0;
        for(int i=0; i< N; i++) {
            if(nodes[i].s >= lastEnd) {
                count++;
                lastEnd = nodes[i].e;
            }
        }
        System.out.println(count);
    }
    static class Node implements Comparable<Node> {
        private int s,e;
        Node(int s, int e) {
            this.s = s;
            this.e = e;
        }
        @Override
        public int compareTo(Node n) {
            if(this.e != n.e) return Integer.compare(this.e, n.e);
            return Integer.compare(this.s,n.s);
        }
    }
}

