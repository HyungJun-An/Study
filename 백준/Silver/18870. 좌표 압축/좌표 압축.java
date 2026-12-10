import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb =new StringBuilder();
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];
        for(int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        Map<Integer,Integer> rank = new HashMap<>();
        int idx =0;
        for(int x : sorted) {
            if(!rank.containsKey(x))
                rank.put(x,idx++);
        }
        for(int x : arr) {
            sb.append(rank.get(x)).append(' ');
        }
        System.out.println(sb);
    }
}

