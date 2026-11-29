import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        long distance[] = new long[N + 1];
        Edge edges[] = new Edge[M + 1];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[1] = 0;
        for(int i =0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            edges[i] = new Edge(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken()));
        }


        for(int i = 1; i<N; i++) {
            for(int j=0; j<M; j++) {
                Edge edge = edges[j];
                if(distance[edge.s] != Integer.MAX_VALUE
                        && distance[edge.e] > distance[edge.s] + edge.c) {
                    distance[edge.e] = distance[edge.s] + edge.c;
                }
            }
        }
        boolean mCycle = false;
        for(int i=0; i<M; i++) {
            Edge edge = edges[i];
            if(distance[edge.e] != Integer.MAX_VALUE
            && distance[edge.e] > distance[edge.s] + edge.c) {
                mCycle = true;
                break;
            }
        }
        if(!mCycle) {
            for(int i=2; i<=N; i++) {
                if(distance[i] == Integer.MAX_VALUE) {
                    System.out.println(-1);
                } else {
                    System.out.println(distance[i]);
                }
            }
        } else {
            System.out.println(-1);
        }
    }
}
class Edge {
    int s, e, c;
    Edge(int s, int e, int c) {
        this.s = s;
        this.e = e;
        this.c = c;
    }
    @Override
    public String toString() {
        return "Edge [s=" + s + ", e=" + e + ", c=" + c + "]";
    }
}
