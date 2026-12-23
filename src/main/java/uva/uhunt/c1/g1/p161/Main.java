package uva.uhunt.c1.g1.p161;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * 161 - Traffic Lights
 * Time limit: 3.000 seconds
 * https://onlinejudge.org/index.php?option=com_onlinejudge&Itemid=8&category=16&page=show_problem&problem=97
 */
public class Main {
    public static void main(final String[] args) {
        final Scanner in = new Scanner(new BufferedInputStream(System.in));
        final PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        final Process process = new Process();

        final LinkedList<Integer> cycles = new LinkedList<>();
        while (in.hasNextInt()) {
            final int cycle = in.nextInt();
            cycles.add(cycle);

            final boolean isTerminated = cycle == 0;
            if (isTerminated) {
                cycles.removeLast();
                final List<TrafficLight> trafficLights = buildTrafficLights(cycles);
                cycles.clear();

                if (!trafficLights.isEmpty()) {
                    final Input input = new Input();
                    input.trafficLights = trafficLights;

                    final Output output = process.process(input);
                    if (output.isSynchronized) {
                        out.format(
                                "%02d:%02d:%02d\n",
                                output.waitTime.hour, output.waitTime.minute, output.waitTime.second
                        );
                    } else {
                        out.println("Signals fail to synchronise in 5 hours");
                    }
                }
            }
        }

        in.close();
        out.flush();
        out.close();
    }

    private static List<TrafficLight> buildTrafficLights(final List<Integer> cycles) {
        return cycles.stream()
                .map(TrafficLight::new)
                .collect(Collectors.toList());
    }
}

class Process {
    private static final int FIVE_HOURS = 5 * 60 * 60;

    public Output process(final Input input) {
        final Output output = new Output();

        for (int timestamp = 0; timestamp <= FIVE_HOURS; timestamp++) {
            if (isSynchronized(input.trafficLights, timestamp)) {
                output.isSynchronized = true;
                output.waitTime = new Clock(timestamp);
                return output;
            }
        }

        output.isSynchronized = false;
        return output;
    }

    private boolean isSynchronized(final List<TrafficLight> trafficLights, final int timestamp) {
        return isGreen(trafficLights, timestamp) && containsNonFirstCycle(trafficLights, timestamp);
    }

    private boolean isGreen(final List<TrafficLight> trafficLights, final int timestamp) {
        return trafficLights.stream().allMatch(trafficLight -> trafficLight.isGreen(timestamp));
    }

    private boolean containsNonFirstCycle(final List<TrafficLight> trafficLights, final int timestamp) {
        return trafficLights.stream().anyMatch(trafficLight -> !trafficLight.isFirstCycle(timestamp));
    }
}

class Input {
    public List<TrafficLight> trafficLights;
}

class Output {
    public boolean isSynchronized;
    public Clock waitTime;
}

class TrafficLight {
    public static final int GREEN = 1;
    public static final int ORANGE = 2;
    public static final int RED = 3;

    private final int greenDuration;
    private final int orangeDuration;
    private final int redDuration;

    public TrafficLight(final int cycle) {
        greenDuration = cycle - 5;
        orangeDuration = 5;
        redDuration = cycle;
    }

    public boolean isGreen(final int timestamp) {
        return getLight(timestamp) == GREEN;
    }

    public boolean isFirstCycle(final int timestamp) {
        return getTotalCycles(timestamp) == 0;
    }

    public int getLight(final int timestamp) {
        final int totalDurations = getTotalDurations();
        final int phase = timestamp % totalDurations;

        if (phase < greenDuration) return GREEN;
        else if (phase < greenDuration + orangeDuration) return ORANGE;
        else return RED;
    }

    public int getTotalCycles(final int timestamp) {
        final int totalDurations = getTotalDurations();
        return timestamp / totalDurations;
    }

    private int getTotalDurations() {
        return greenDuration + orangeDuration + redDuration;
    }
}

class Clock {
    public final int hour;
    public final int minute;
    public final int second;

    public Clock(final int timestamp) {
        this.hour = timestamp / 3600;
        this.minute = timestamp % 3600 / 60;
        this.second = timestamp % 60;
    }
}
