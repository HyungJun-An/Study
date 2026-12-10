import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Queue<Integer> q = new PriorityQueue<Integer>((a,b) -> {
            int absA = Math.abs(a), absB = Math.abs(b);
            if(absA!=absB) return Integer.compare(absA,absB);
            return Integer.compare(a,b);
        });
        StringBuilder sb = new StringBuilder();
        int count = Integer.parseInt(br.readLine());
        int num = 0;
        for(int i=0; i<count; i++) {
            num = Integer.parseInt(br.readLine());
            if(num ==0) {
                sb.append(q.isEmpty() ? 0 : q.poll()).append("\n");
                continue;
            }
            q.add(num);
        }
        System.out.println(sb);
    }
}
