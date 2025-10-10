package org.diffeazy.experiments.stream.function;

import java.util.function.Function;

public class NormalizeFunction<T extends Number> implements Function<T, Double> {

    private T lower;
    private T upper;

    public NormalizeFunction(T lower, T upper) {
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public Double apply(T t) {
        double val = (t.doubleValue() - lower.doubleValue()) / (upper.doubleValue() - lower.doubleValue());
        if (val < .0) {
            return .0;
        }
        if (val > 1.0) {
            return 1.0;
        }
        return val;
    }
}
