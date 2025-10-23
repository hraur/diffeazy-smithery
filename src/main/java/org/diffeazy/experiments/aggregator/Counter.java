package org.diffeazy.experiments.aggregator;

import org.diffeazy.experiments.mechanism.LaplacianMechanism;
import org.diffeazy.experiments.mechanism.MechanismType;
import org.diffeazy.experiments.result.DpResult;

public class Counter<T> implements DpAggregator<T, Long> {

    private static final LaplacianMechanism LAPLACIAN_MECHANISM = new LaplacianMechanism();

    private long count = 0;
    private double epsilon;

    public Counter(double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon value should be positive.");
        }
        this.epsilon = epsilon;
    }

    public void aggregate(T t) {
        count = count + 1;
    }

    public double getSensitivity() {
        return 1.0;
    }

    public double getEpsilon() {
        return epsilon;
    }

    public DpResult<Long> get() {
        return new DpResult.Builder<Long>()
                .withValue((long) (count + LAPLACIAN_MECHANISM.get(getSensitivity(), epsilon)))
                .withMechanismType(MechanismType.LAPLACIAN)
                .withEpsilon(epsilon)
                .build();
    }
}
