import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

/*
    // 도시 개수 N (1 <= N <= 500)
    // 노선 개수 M (1 <= M <= 6,000)
    // 시간 C (-10,000 <= C <= 10,000)

    1. 아이디어 : 음수 가중치가 존재하므로 벨만-포드(Bellman-Ford) 알고리즘을 사용한다.
       - 1번 도시에서 출발하는 최단 거리를 구하되, 최대 (N - 1)번 모든 간선을 확인하며 최단 거리를 갱신한다.
       - 출발 노드가 아직 도달 불가능한 상태가 아니고, (도착 노드 최단 거리 > 출발 노드 최단 거리 + 가중치)이면 값을 갱신한다.
       - (N - 1)번 반복 후에도 한 번 더 갱신이 발생하면 음수 사이클이 존재한다는 뜻이므로 -1을 출력한다.
       - 음수 사이클이 없을 때 특정 도시까지 도달하지 못한 경우 -1, 도달 가능하면 최단 시간을 출력한다.

    2. 시간복잡도 : O(N * M)
       - 외부 루프가 최대 N번(최단 거리 갱신 N-1번 + 음수 사이클 확인 1번) 돌고, 내부에서 모든 간선 M개를 순회하므로
         최대 연산 횟수는 약 500 * 6,000 = 3,000,000번 수준으로 시간 제한 내에 충분하다.

    3. 자료구조 :
       - Edge 클래스 배열 (Edge[M + 1]): 출발 도시(s), 도착 도시(e), 이동 시간(c)을 묶어 간선 리스트로 관리
       - 최단 거리 배열 (long[] distance): 오버플로를 방지하기 위해 long 타입 사용 (최대 약 6,000 * -10,000 = -60,000,000이지만 안전하게 long 사용)
*/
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

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            edges[i] = new Edge(
                Integer.parseInt(st.nextToken()),
                Integer.parseInt(st.nextToken()),
                Integer.parseInt(st.nextToken())
            );
        }

        // (N - 1)번 모든 간선을 확인하며 최단 거리 갱신
        for (int i = 1; i < N; i++) {
            for (int j = 0; j < M; j++) {
                Edge edge = edges[j];
                if (distance[edge.s] != Integer.MAX_VALUE
                        && distance[edge.e] > distance[edge.s] + edge.c) {
                    distance[edge.e] = distance[edge.s] + edge.c;
                }
            }
        }

        // 음수 사이클 존재 여부 확인
        boolean mCycle = false;
        for (int i = 0; i < M; i++) {
            Edge edge = edges[i];
            if (distance[edge.s] != Integer.MAX_VALUE
                    && distance[edge.e] > distance[edge.s] + edge.c) {
                mCycle = true;
                break;
            }
        }

        if (!mCycle) {
            for (int i = 2; i <= N; i++) {
                if (distance[i] == Integer.MAX_VALUE) {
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