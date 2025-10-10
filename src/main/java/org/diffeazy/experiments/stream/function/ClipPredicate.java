package org.diffeazy.experiments.stream.function;

import java.util.function.Function;
import java.util.function.Predicate;

public final class ClipPredicate<T, R> implements Predicate<T> {

    private Function<? super T, ? extends R> mapper;
    private Comparable<R> lower;
    private Comparable<R> upper;

    public ClipPredicate(Function<? super T, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        this.mapper = mapper;
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public boolean test(T t) {
        R x = mapper.apply(t);
        if (lower.compareTo(x) > 0) {
            return false;
        }
        if (upper.compareTo(x) < 0) {
            return false;
        }
        return true;
    }
}
