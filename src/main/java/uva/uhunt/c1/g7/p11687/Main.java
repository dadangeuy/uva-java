package uva.uhunt.c1.g7.p11687;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 11687 - Digits
 * Time limit: 1.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=24&page=show_problem&problem=2734
 */
public class Main {
    public static void main(String... args) {
        Scanner in = new Scanner(new BufferedInputStream(System.in, 1 << 16));
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));

        String number;
        while (!(number = in.next()).equals("END")) {
            int sequence = getSmallestEqualSequence(number);
            out.println(sequence);
        }

        in.close();
        out.flush();
        out.close();
    }

    private static int getSmallestEqualSequence(String number) {
        int sequence = 1;
        while (!number.equals(String.valueOf(number.length()))) {
            ++sequence;
            number = String.valueOf(number.length());
        }
        return sequence;
    }
}
