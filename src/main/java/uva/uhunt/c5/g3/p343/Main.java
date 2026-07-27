package uva.uhunt.c5.g3.p343;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 343 - What Base Is This?
 * Time limit: 3.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=24&page=show_problem&problem=279
 */
public class Main {
    public static void main(final String... args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        while (in.hasNext()) {
            final Input input = new Input();
            input.numberX = in.next();
            input.numberY = in.next();

            final Output output = process.process(input);
            if (output.hasMatches) {
                out.format("%s (base %d) = %s (base %d)\n", input.numberX, output.baseX, input.numberY, output.baseY);
            } else {
                out.format("%s is not equal to %s in any base 2..36\n", input.numberX, input.numberY);
            }
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Input {
    public String numberX;
    public String numberY;
}

class Output {
    public boolean hasMatches;
    public int baseX;
    public int baseY;
}

class Process {
    private static final long INVALID = -1;

    public Output process(final Input input) {
        final Output output = new Output();
        output.hasMatches = false;

        for (int baseX = 2; baseX <= 36; baseX++) {
            final long valueX = parseLong(input.numberX, baseX);
            if (valueX == INVALID) continue;

            for (int baseY = 2; baseY <= 36; baseY++) {
                final long valueY = parseLong(input.numberY, baseY);
                if (valueY == INVALID) continue;

                final boolean matches = valueX == valueY;
                if (matches) {
                    output.hasMatches = true;
                    output.baseX = baseX;
                    output.baseY = baseY;
                    return output;
                }
            }
        }

        return output;
    }

    private long parseLong(final String number, final int base) {
        try {
            return Long.parseLong(number, base);
        } catch (NumberFormatException e) {
            return INVALID;
        }
    }
}
