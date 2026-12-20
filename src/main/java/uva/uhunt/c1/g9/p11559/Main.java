package uva.uhunt.c1.g9.p11559;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * 11559 - Event Planning
 * Time limit: 1.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&page=show_problem&problem=2595
 */
public class Main {
    public static void main(String[] args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        while (in.hasNextInt()) {
            final Input input = new Input();
            input.totalParticipants = in.nextInt();
            input.totalBudgets = in.nextInt();
            input.totalHotels = in.nextInt();
            input.totalWeeks = in.nextInt();

            input.pricePerPersonPerHotel = new int[input.totalHotels];
            input.totalBedsPerHotelPerWeek = new int[input.totalHotels][input.totalWeeks];
            for (int hotel = 0; hotel < input.totalHotels; hotel++) {
                input.pricePerPersonPerHotel[hotel] = in.nextInt();
                for (int week = 0; week < input.totalWeeks; week++) {
                    input.totalBedsPerHotelPerWeek[hotel][week] = in.nextInt();
                }
            }

            final Output output = process.process(input);
            if (output.isPossible) out.println(output.minTotalCosts);
            else out.println("stay home");
        }

        in.close();
        out.flush();
        out.close();
    }
}

class Process {
    public Output process(final Input input) {
        final Output output = new Output();

        int minTotalCosts = Integer.MAX_VALUE;
        for (int week = 0; week < input.totalWeeks; week++) {
            for (int hotel = 0; hotel < input.totalHotels; hotel++) {
                final int totalBeds = input.totalBedsPerHotelPerWeek[hotel][week];
                final boolean hasEnoughBeds = totalBeds >= input.totalParticipants;
                if (!hasEnoughBeds) continue;

                final int pricePerPerson = input.pricePerPersonPerHotel[hotel];
                final int totalCosts = pricePerPerson * input.totalParticipants;
                final boolean withinTotalBudgets = totalCosts <= input.totalBudgets;
                if (!withinTotalBudgets) continue;

                minTotalCosts = Math.min(minTotalCosts, totalCosts);
            }
        }

        output.isPossible = minTotalCosts != Integer.MAX_VALUE;
        output.minTotalCosts = minTotalCosts;
        return output;
    }
}

class Input {
    public int totalParticipants;
    public int totalBudgets;
    public int totalHotels;
    public int totalWeeks;
    public int[] pricePerPersonPerHotel;
    public int[][] totalBedsPerHotelPerWeek;
}

class Output {
    public boolean isPossible;
    public int minTotalCosts;
}
