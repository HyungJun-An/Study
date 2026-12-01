/*
    1. 아이디어 : 최대 이익을 구하는 벨만-포드 변형. (N-1)번 갱신 후 E가 초기값이면 gg 출력,
              이후 추가 반복(N + 100회)을 돌며 사이클의 이득이 E까지 전파되어 maxMoney[E]가 증가하면 Gee 출력.
    2. 시간 복잡도 : O((N + K) * M) (K는 추가 반복 횟수; N, M이 최대 50이라 연산 횟수가 매우 작아 시간 제한 내 충분)
    3. 자료구조 : 간선 저장용 Node[] 배열, 도시별 수입 long[] money, 도착 시 최대 보유 금액 long[] maxMoney
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int S = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Node[] node = new Node[M];
        long[] money = new long[N];
        long[] maxMoney = new long[N];
        Arrays.fill(maxMoney, Long.MIN_VALUE / 4);
        for(int i=0; i<M; i++) {
            st = new StringTokenizer(br.readLine());
            node[i] = new Node(
                    Integer.parseInt(st.nextToken()), // s
                    Integer.parseInt(st.nextToken()), // e
                    Integer.parseInt(st.nextToken())  // c
                            );
        }
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            money[i] = Long.parseLong(st.nextToken());
        }
        maxMoney[S] = money[S];

        for(int i=0; i< N -1; i++) {
            for (int j = 0; j < M; j++) {
                Node cur = node[j];
                if (maxMoney[cur.s] != Long.MIN_VALUE / 4) {
                    long nextMoney = maxMoney[cur.s] + money[cur.e] - cur.c;
                    if (maxMoney[cur.e] < nextMoney) {
                        maxMoney[cur.e] = nextMoney;
                    }
                }
            }
        }
        if(maxMoney[E] == Long.MIN_VALUE / 4) {
            System.out.println("gg");
            return;
        }
        long baseMoney = maxMoney[E];
        boolean isGee = false;
        for(int i =0; i< N + 100; i++) {
            for(int j=0; j< M; j++) {
                Node cur = node[j];
                if(maxMoney[cur.s] != Long.MIN_VALUE / 4) {
                    long nextMoney = maxMoney[cur.s] + money[cur.e] - cur.c;
                    if (maxMoney[cur.e] < nextMoney) {
                        maxMoney[cur.e] = nextMoney;
                        boolean[] visited = new boolean[N];
                        if (canReach(cur.e, E, node, visited)) {
                            System.out.println("Gee");
                            return;
                        }
                    }
                }
            }
            if(baseMoney < maxMoney[E]) {
                isGee = true;
                break;
            }
        }
        if( isGee) {
            System.out.println("Gee");
        } else {
            System.out.println(maxMoney[E]);
        }
    }
    static boolean canReach(int now, int target, Node[] edges, boolean[] visited) {
        if (now == target) {
            return true;
        }
        visited[now] = true;

        for (Node edge : edges) {
            if (edge.s == now && !visited[edge.e]) {
                if (canReach(edge.e, target, edges, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
}
class Node{
    int s,e,c;
    Node(int s, int e, int c){
        this.s = s;
        this.e = e;
        this.c = c;
    }
}
