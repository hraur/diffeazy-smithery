package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.aggregator.Counter;
import org.diffeazy.experiments.aggregator.DpAggregator;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.preprocessor.DpPreprocessor;
import org.diffeazy.experiments.result.DpResult;
import org.diffeazy.experiments.stream.wrapper.StreamWrapper;

import java.util.Objects;

public abstract class AbstractDpStream<T, SELF extends AbstractDpStream> {

    private StreamWrapper<T> stream;
    private DifferentialPrivacyBudget budget;

    public SELF preprocess(DpPreprocessor<T, T> preprocessor) {
        return newInstance(getBudget(), getStream().map(preprocessor.getMapper()).filter(Objects::nonNull));
    }

    public <R> DpResult<R> aggregate(DpAggregator<T, R> aggregator) {
        getBudget().spend(aggregator.getEpsilon());
        getStream().forEach(aggregator::aggregate);
        return aggregator.get();
    }

    public DpResult<Long> count(double epsilon) {
        return aggregate(new Counter<>(epsilon));
    }

    protected abstract SELF newInstance(DifferentialPrivacyBudget budget, StreamWrapper<T> stream);

    protected DifferentialPrivacyBudget getBudget() {
        return this.budget;
    }

    protected void setDifferentialPrivacyBudget(DifferentialPrivacyBudget budget) {
        Objects.requireNonNull(budget);
        this.budget = budget;
    }

    protected StreamWrapper<T> getStream() {
        return this.stream;
    }

    protected void setStream(StreamWrapper<T> stream) {
        this.stream = stream;
    }
}
