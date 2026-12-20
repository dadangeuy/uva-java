package uva.uhunt.c1.g7.p11507;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 11507 - Bender B. Rodríguez Problem
 * Time limit: 4.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&page=show_problem&problem=2502
 */
public class Main {
    public static void main(String[] args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        while (in.hasNextInt()) {
            final Input input = new Input();
            input.totalSegments = in.nextInt();
            if (input.totalSegments == 0) break;

            input.decisions = new String[input.totalSegments - 1];
            for (int i = 0; i < input.decisions.length; i++) {
                input.decisions[i] = in.next();
            }

            final Output output = process.process(input);
            out.println(output.direction);
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Process {
    private static final String[] AXISES = new String[]{"+x", "-x", "+y", "-y", "+z", "-z"};
    private static final int X_POS = 0;
    private static final int X_NEG = 1;
    private static final int Y_POS = 2;
    private static final int Y_NEG = 3;
    private static final int Z_POS = 4;
    private static final int Z_NEG = 5;

    public Output process(final Input input) {
        final String[] relativeAxises = AXISES.clone();
        for (int i = input.decisions.length - 1; i >= 0; i--) {
            final String decision = input.decisions[i];
            bend(relativeAxises, decision);
        }

        final Output output = new Output();
        output.direction = relativeAxises[0];
        return output;
    }

    private void bend(final String[] relativeAxises, final String decision) {
        final String[] initialRelativeAxises = relativeAxises.clone();
        switch (decision) {
            case "+y": {
                relativeAxises[X_POS] = initialRelativeAxises[Y_POS];
                relativeAxises[X_NEG] = initialRelativeAxises[Y_NEG];
                relativeAxises[Y_POS] = initialRelativeAxises[X_NEG];
                relativeAxises[Y_NEG] = initialRelativeAxises[X_POS];
                return;
            }
            case "-y": {
                relativeAxises[X_POS] = initialRelativeAxises[Y_NEG];
                relativeAxises[X_NEG] = initialRelativeAxises[Y_POS];
                relativeAxises[Y_POS] = initialRelativeAxises[X_POS];
                relativeAxises[Y_NEG] = initialRelativeAxises[X_NEG];
                return;
            }
            case "+z": {
                relativeAxises[X_POS] = initialRelativeAxises[Z_POS];
                relativeAxises[X_NEG] = initialRelativeAxises[Z_NEG];
                relativeAxises[Z_POS] = initialRelativeAxises[X_NEG];
                relativeAxises[Z_NEG] = initialRelativeAxises[X_POS];
                return;
            }
            case "-z": {
                relativeAxises[X_POS] = initialRelativeAxises[Z_NEG];
                relativeAxises[X_NEG] = initialRelativeAxises[Z_POS];
                relativeAxises[Z_POS] = initialRelativeAxises[X_POS];
                relativeAxises[Z_NEG] = initialRelativeAxises[X_NEG];
                return;
            }
            case "No": {
                // Do nothing
            }
        }
    }
}

class Input {
    public int totalSegments;
    public String[] decisions;
}

class Output {
    public String direction;
}
