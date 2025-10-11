package org.diffeazy.experiments.stream;


import org.diffeazy.experiments.mechanism.MechanismType;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.result.DpResult;
import org.diffeazy.experiments.stream.function.ClampFunction;

import java.util.function.Function;
import java.util.stream.Stream;

public class DpDoubleStream extends AbstractDpStream<Double, DpDoubleStream> {

    public <T> DpStream<T> mapToObj(Function<? super Double, ? extends T> mapper) {
        return DpStream.of(getBudget(), getStream().map(mapper));
    }

    public DpResult<Double> sum(double epsilon, double low, double upper) {
        getBudget().spend(epsilon);
        double sum = clamp(low, upper)
                .getStream()
                .reduce(.0, Double::sum);
        sum = sum + getLaplacianMechanism().get(upper - low, epsilon);
        return new DpResult.Builder<Double>()
                .withValue(sum)
                .withMechanismType(MechanismType.LAPLACIAN)
                .withEpsilon(epsilon)
                .build();
    }

    public DpResult<Double> sum(double epsilon) {
        getBudget().spend(epsilon);
        SummaryStats summaryStats = getStream().collect(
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
        double sum = summaryStats.sum + getLaplacianMechanism().get(summaryStats.max - summaryStats.min + 1, epsilon);
        return new DpResult.Builder<Double>()
                .withValue(sum)
                .withMechanismType(MechanismType.LAPLACIAN)
                .withEpsilon(epsilon)
                .build();
    }

    protected DpDoubleStream clamp(double lower, double upper) {
        return of(getBudget(), getStream().map(new ClampFunction<>(lower, upper)));
    }

    @Override
    protected DpDoubleStream newInstance(DifferentialPrivacyBudget budget, Stream<Double> stream) {
        return of(budget, stream);
    }

    public static DpDoubleStream of(DifferentialPrivacyBudget budget, Double... values) {
        return of(budget, Stream.of(values));
    }

    public static DpDoubleStream of(DifferentialPrivacyBudget budget, Stream<Double> stream) {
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
