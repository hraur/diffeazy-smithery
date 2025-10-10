package org.diffeazy.experiments.stream;


import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.stream.function.ClampFunction;
import org.diffeazy.experiments.stream.function.ClipFunction;

import java.util.function.Function;
import java.util.stream.Stream;

public class DpDoubleStream extends DpStream<Double> {

    @Override
    public <R extends Comparable<R>> DpDoubleStream clip(Function<? super Double, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        return ofDoubleStream(getBudget(), getStream().filter(ClipFunction.clip(mapper, lower, upper)));
    }

    public double sum(double epsilon, double low, double upper) {
        getBudget().spend(epsilon);
        double sum = clamp(low, upper)
                .getStream()
                .reduce(.0, Double::sum);
        return sum + getLaplacianMechanism().get(upper - low, epsilon);
    }

    public double sum(double epsilon) {
        getBudget().spend(epsilon);
        SummaryStats sum = getStream().collect(
                SummaryStats::new,
                (stats, x) -> {
                    stats.sum = stats.sum + x;
                    stats.n = stats.n + 1;
                    stats.min = Math.min(stats.min, x);
                    stats.max = Math.max(stats.max, x);
                },
                (stats1, stats2) -> {
                    stats1.sum = stats1.sum + stats2.sum;
                    stats1.n = stats1.n + stats2.n;
                    stats1.min = Math.min(stats1.min, stats2.min);
                    stats1.max = Math.max(stats1.max, stats2.max);
                });
        return sum.sum + getLaplacianMechanism().get(sum.max - sum.min + 1, epsilon);
    }

    protected DpDoubleStream clamp(double lower, double upper) {
        return ofDoubleStream(getBudget(), getStream().map(ClampFunction.clamp(lower, upper)));
    }

    public static DpDoubleStream of(DifferentialPrivacyBudget budget, Double... values) {
        return ofDoubleStream(budget, Stream.of(values));
    }

    public static DpDoubleStream ofDoubleStream(DifferentialPrivacyBudget budget, Stream<Double> stream) {
        DpDoubleStream doubleStream = new DpDoubleStream();
        doubleStream.setDifferentialPrivacyBudget(budget);
        doubleStream.setStream(stream);
        return doubleStream;
    }

    private static final class SummaryStats {
        int n;
        double sum;
        double min = Double.MAX_VALUE;
        double max = Double.MIN_VALUE;
    }
}
