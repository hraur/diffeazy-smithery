package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.mechanism.LaplacianMechanism;
import org.diffeazy.experiments.mechanism.MechanismType;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.result.DpResult;
import org.diffeazy.experiments.stream.function.ClipPredicate;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Stream;

public abstract class AbstractDpStream<T, SELF extends AbstractDpStream> {

    private final LaplacianMechanism laplacianMechanism = new LaplacianMechanism();
    private Stream<T> stream;
    private DifferentialPrivacyBudget budget;

    public SELF filter(Predicate<? super T> predicate) {
        return newInstance(getBudget(), getStream().filter(predicate));
    }

    public <R extends Comparable<R>> SELF clip(Function<? super T, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        return newInstance(getBudget(), getStream().filter(new ClipPredicate<>(mapper, lower, upper)));
    }

    public <R, A> R collect(Collector<? super T, A, R> collector) {
        return getStream().collect(collector);
    }

    public DpResult<Long> count(double epsilon) {
        getBudget().spend(epsilon);
        long n = (long) (getStream().count() + laplacianMechanism.get(1, epsilon));
        return new DpResult.Builder<Long>()
                .withValue(n)
                .withMechanismType(MechanismType.LAPLACIAN)
                .withEpsilon(epsilon)
                .build();
    }

    protected abstract SELF newInstance(DifferentialPrivacyBudget budget, Stream<T> stream);

    protected DifferentialPrivacyBudget getBudget() {
        return this.budget;
    }

    protected void setDifferentialPrivacyBudget(DifferentialPrivacyBudget budget) {
        Objects.requireNonNull(budget);
        this.budget = budget;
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
}
