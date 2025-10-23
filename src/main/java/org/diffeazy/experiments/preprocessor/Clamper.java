package org.diffeazy.experiments.preprocessor;

import org.diffeazy.experiments.stream.wrapper.MapperWrapper;

public class Clamper<T extends Comparable<T>> implements DpPreprocessor<T, T> {

    private T lower;
    private T upper;

    public Clamper(T lower, T upper) {
        if (lower.compareTo(upper) > 0) {
            throw new IllegalArgumentException("Lower value should be smaller than the upper value.");
        }
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public MapperWrapper<T, T> getMapper() {
        return t -> {
            if (lower.compareTo(t) > 0) {
                return lower;
            }
            if (upper.compareTo(t) < 0) {
                return upper;
            }
            return t;
        };
    }
}
