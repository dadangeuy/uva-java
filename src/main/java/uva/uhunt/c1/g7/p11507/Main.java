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
            input.wireLength = in.nextInt();
            if (input.wireLength == 0) break;

            input.decisions = new String[input.wireLength - 1];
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
    private static final String[] FIRST_DIRECTIONS = new String[]{"+x", "-x", "+y", "-y", "+z", "-z"};
    private static final int RIGHT = 0;
    private static final int LEFT = 1;
    private static final int UP = 2;
    private static final int DOWN = 3;
    private static final int FRONT = 4;
    private static final int BACK = 5;

    public Output process(final Input input) {
        final String[] directions = FIRST_DIRECTIONS.clone();
        for (int segment = input.decisions.length - 1; segment >= 0; segment--) {
            final String decision = input.decisions[segment];
            bend(directions, decision);
        }

        final Output output = new Output();
        output.direction = directions[RIGHT];
        return output;
    }

    private void bend(final String[] directions, final String decision) {
        final String[] prevDirections = directions.clone();
        switch (decision) {
            case "+y": {
                directions[RIGHT] = prevDirections[UP];
                directions[LEFT] = prevDirections[DOWN];
                directions[UP] = prevDirections[LEFT];
                directions[DOWN] = prevDirections[RIGHT];
                return;
            }
            case "-y": {
                directions[RIGHT] = prevDirections[DOWN];
                directions[LEFT] = prevDirections[UP];
                directions[UP] = prevDirections[RIGHT];
                directions[DOWN] = prevDirections[LEFT];
                return;
            }
            case "+z": {
                directions[RIGHT] = prevDirections[FRONT];
                directions[LEFT] = prevDirections[BACK];
                directions[FRONT] = prevDirections[LEFT];
                directions[BACK] = prevDirections[RIGHT];
                return;
            }
            case "-z": {
                directions[RIGHT] = prevDirections[BACK];
                directions[LEFT] = prevDirections[FRONT];
                directions[FRONT] = prevDirections[RIGHT];
                directions[BACK] = prevDirections[LEFT];
                return;
            }
            case "No": {
                // Do nothing
            }
        }
    }
}

class Input {
    public int wireLength;
    public String[] decisions;
}

class Output {
    public String direction;
}
