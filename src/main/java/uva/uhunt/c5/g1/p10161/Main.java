package uva.uhunt.c5.g1.p10161;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 10161 - Ant on a Chessboard
 * Time limit: 3.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=24&page=show_problem&problem=1102
 */
public class Main {
    public static void main(final String... args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        while (in.hasNextInt()) {
            final Input input = new Input();
            input.time = in.nextInt();
            if (input.time == 0) break;

            final Output output = process.process(input);
            out.format("%d %d\n", output.column, output.row);
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Input {
    public long time;
}

class Output {
    public long column;
    public long row;
}

class Process {
    public Output process(final Input input) {
        final Pattern pattern = getPattern(input.time);
        final long[] cell = getCell(pattern, input.time);

        final Output output = new Output();
        output.column = cell[0];
        output.row = cell[1];
        return output;
    }

    private Pattern getPattern(final long time) {
        final long base = Math.round(Math.ceil(Math.sqrt(time))) - 1;
        return new Pattern(base);
    }

    private long[] getCell(final Pattern pattern, final long time) {
        long column = pattern.base + 1, row = pattern.base + 1;
        if (between(time, pattern.upright(), pattern.upleft())) {
            final long miss = Math.abs(time - pattern.upright());
            column -= miss;
        } else if (between(time, pattern.upright(), pattern.downright())) {
            final long miss = Math.abs(time - pattern.upright());
            row -= miss;
        }
        return new long[]{column, row};
    }

    private boolean between(final long value, final long range1, final long range2) {
        final long min = Math.min(range1, range2), max = Math.max(range1, range2);
        return min <= value && value <= max;
    }
}

class Pattern {
    public final long base;

    public Pattern(final long base) {
        this.base = base;
    }

    public long min() {
        return (base * base) + 1;
    }

    public long max() {
        final long base1 = base + 1;
        return (base1 * base1);
    }

    public long upright() {
        return min() + base;
    }

    public long upleft() {
        return even()? max() : min();
    }

    public long downright() {
        return even()? min() : max();
    }

    public boolean even() {
        return base % 2 == 0;
    }
}
