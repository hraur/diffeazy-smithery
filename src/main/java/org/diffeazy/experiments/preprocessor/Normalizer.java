package org.diffeazy.experiments.preprocessor;

import org.diffeazy.experiments.stream.wrapper.MapperWrapper;

public class Normalizer<T extends Number> implements DpPreprocessor<T, Double> {

    private T lower;
    private T upper;

    public Normalizer(T lower, T upper) {
        if (lower.doubleValue() > upper.doubleValue()) {
            throw new IllegalArgumentException("Lower value should be smaller than the upper value.");
        }
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public MapperWrapper<T, Double> getMapper() {
        return t -> {
            double val = (t.doubleValue() - lower.doubleValue()) / (upper.doubleValue() - lower.doubleValue());
            if (val < .0) {
                return .0;
            }
            if (val > 1.0) {
                return 1.0;
            }
            return val;
        };
    }
}
