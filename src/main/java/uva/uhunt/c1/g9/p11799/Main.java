package uva.uhunt.c1.g9.p11799;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 11799 - Horror Dash
 * Time limit: 1.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&page=show_problem&problem=2899
 */
public class Main {
    public static void main(String[] args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        final int totalCases = in.nextInt();
        for (int caseId = 1; caseId <= totalCases; caseId++) {
            final Input input = new Input();
            input.caseId = caseId;
            input.totalCreatures = in.nextInt();
            input.speedPerCreature = new int[input.totalCreatures];
            for (int i = 0; i < input.totalCreatures; i++) {
                input.speedPerCreature[i] = in.nextInt();
            }

            final Output output = process.process(input);
            out.format("Case %d: %d\n", output.caseId, output.clownSpeed);
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Process {
    public Output process(final Input input) {
        int maxSpeed = input.speedPerCreature[0];
        for (int i = 1; i < input.totalCreatures; i++) {
            if (input.speedPerCreature[i] > maxSpeed) {
                maxSpeed = input.speedPerCreature[i];
            }
        }

        final Output output = new Output();
        output.caseId = input.caseId;
        output.clownSpeed = maxSpeed;
        return output;
    }
}

class Input {
    public int caseId;
    public int totalCreatures;
    public int[] speedPerCreature;
}

class Output {
    public int caseId;
    public int clownSpeed;
}