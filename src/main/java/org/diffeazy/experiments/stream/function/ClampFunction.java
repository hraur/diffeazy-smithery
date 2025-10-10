package org.diffeazy.experiments.stream.function;

import java.util.function.Function;

public class ClampFunction {

    public static <T extends Comparable<T>> Function<? super T, ? extends T> clamp(T lower, T upper) {
        return entry -> {
            if (lower.compareTo(entry) > 0) {
                return lower;
            }
            if (upper.compareTo(entry) < 0) {
                return upper;
            }
            return entry;
        };
    }
}
