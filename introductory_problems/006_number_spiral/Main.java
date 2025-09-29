import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long x = Long.parseLong(st.nextToken()) - 1;
            long y = Long.parseLong(st.nextToken()) - 1;

            long layer = Math.max(x, y);
            long lastLayerMaxValue = layer * layer;
            long offset = layer%2 == 0 ? (layer - x + y + 1) : (layer - y + x + 1);
            sb.append(lastLayerMaxValue + offset).append("\n");
        }
        System.out.print(sb.toString());
        br.close();
    }
