package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.result.DpResult;
import org.diffeazy.experiments.mechanism.LaplacianMechanism;
import org.diffeazy.experiments.mechanism.MechanismType;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.stream.function.ClipPredicate;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Stream;

public class DpStream<T> {

    private final LaplacianMechanism laplacianMechanism = new LaplacianMechanism();
    private Stream<T> stream;
    private DifferentialPrivacyBudget budget;

    public DpStream<T> filter(Predicate<? super T> predicate) {
        return DpStream.of(budget, stream.filter(predicate));
    }

    public <R> DpStream<R> map(Function<? super T, ? extends R> mapper) {
        return DpStream.of(budget, stream.map(mapper));
    }

    public DpDoubleStream mapToDouble(Function<? super T, Double> mapper) {
        return DpDoubleStream.ofDoubleStream(budget, stream.map(mapper));
    }

    public <R, A> R collect(Collector<? super T, A, R> collector) {
        return stream.collect(collector);
    }

    public <R extends Comparable<R>> DpStream<T> clip(Function<? super T, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        return of(budget, stream.filter(new ClipPredicate<>(mapper, lower, upper)));
    }

    public DpResult<Long> count(double epsilon) {
        getBudget().spend(epsilon);
        long n = (long) (stream.count() + laplacianMechanism.get(1, epsilon));
        return new DpResult.Builder<Long>()
                .withValue(n)
                .withMechanismType(MechanismType.LAPLACIAN)
                .withEpsilon(epsilon)
                .build();
    }

    protected DifferentialPrivacyBudget getBudget() {
        return this.budget;
    }

    protected Stream<T> getStream() {
        return this.stream;
    }

    protected void setStream(Stream<T> stream) {
        this.stream = stream;
    }

    protected LaplacianMechanism getLaplacianMechanism() {
        return this.laplacianMechanism;
    }

    protected void setDifferentialPrivacyBudget(DifferentialPrivacyBudget budget) {
        Objects.requireNonNull(budget);
        this.budget = budget;
    }

    public static <T> DpStream<T> of(DifferentialPrivacyBudget budget, T... values) {
        return of(budget, Stream.of(values));
    }

    public static <T> DpStream<T> of(DifferentialPrivacyBudget budget, Stream<T> stream) {
        DpStream<T> dpStream = new DpStream<>();
        dpStream.setDifferentialPrivacyBudget(budget);
        dpStream.stream = stream;
        return dpStream;
    }
}