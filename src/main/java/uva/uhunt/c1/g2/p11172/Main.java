package uva.uhunt.c1.g2.p11172;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 11172 - Relational Operator
 * Time limit: 3.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&page=show_problem&problem=2113
 */
public class Main {
    public static void main(String[] args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        final int totalCases = in.nextInt();

        for (int i = 0; i < totalCases; i++) {
            final Input input = new Input();
            input.a = in.nextInt();
            input.b = in.nextInt();

            final Output output = process.process(input);
            out.println(output.operator);
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Process {
    public Output process(final Input input) {
        final Output output = new Output();

        if (input.a < input.b) output.operator = '<';
        else if (input.a > input.b) output.operator = '>';
        else output.operator = '=';

        return output;
    }
}

class Input {
    public int a;
    public int b;
}

class Output {
    public char operator;
}
