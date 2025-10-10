package org.diffeazy.experiments.stream.function;

import java.util.function.Function;
import java.util.function.Predicate;

public final class ClipFunction {

    private ClipFunction() {
    }

    public static <T, R> Predicate<T> clip(Function<? super T, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        return entry -> {
            R x = mapper.apply(entry);
            if (lower.compareTo(x) > 0) {
                return false;
            }
            if (upper.compareTo(x) < 0) {
                return false;
            }
            return true;
        };
    }
}
