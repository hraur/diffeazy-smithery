package org.diffeazy.experiments.stream.function;

import java.util.function.UnaryOperator;

public class ClampFunction<T extends Comparable<T>> implements UnaryOperator<T> {

    private T lower;
    private T upper;

    public ClampFunction(T lower, T upper) {
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public T apply(T t) {
        if (lower.compareTo(t) > 0) {
            return lower;
        }
        if (upper.compareTo(t) < 0) {
            return upper;
        }
        return t;
    }
}
