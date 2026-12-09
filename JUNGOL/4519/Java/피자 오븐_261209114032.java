// JUNGOL #4519 · 피자 오븐
// https://jungol.co.kr/problem/4519
// Solved At: 2026-12-09 11:40:32 KST
// Language: Java
// Execution Time: 134 ms
// Memory: 33440 MB

import java.io.*;
import java.util.*;

public class Main {
    public static String func(int n) {
        int addh = 0; // +60
        int addt = 0; // +10
        int mint = 0; // -10
        int addo = 0; // +1
        int mino = 0; // -1

        addh = n / 60;
        n %= 60;

        if (n > 35) {
            addh++;
            n -= 60;
        }

        if (n >= 0) {
            addt = n / 10;
            n %= 10;
            if (n > 5) {
                addt++;
                mino = 10 - n;
            } else {
                addo = n;
            }
        } else {
            n = -n;
            mint = n / 10;
            n %= 10;
            if (n > 5) {
                mint++;
                addo = 10 - n;
            } else {
                mino = n;
            }
        }

        return addh + " " + addt + " " + mint + " " + addo + " " + mino + "\n";
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int N = Integer.parseInt(br.readLine());

        for (int i = 0; i < N; i++) {
            int n = Integer.parseInt(br.readLine());
            sb.append(func(n));
        }

        System.out.print(sb);
    }
}
