package org.diffeazy.experiments.preprocessor;

import org.diffeazy.experiments.stream.wrapper.MapperWrapper;

public final class Clipper<T, R> implements DpPreprocessor<T, T> {

    private MapperWrapper<? super T, ? extends R> mapper;
    private Comparable<R> lower;
    private Comparable<R> upper;

    public Clipper(MapperWrapper<? super T, ? extends R> mapper, Comparable<R> lower, Comparable<R> upper) {
        this.mapper = mapper;
        this.lower = lower;
        this.upper = upper;
    }

    @Override
    public MapperWrapper<T, T> getMapper() {
        return t -> {
            R x = mapper.map(t);
            if (lower.compareTo(x) > 0) {
                return null;
            }
            if (upper.compareTo(x) < 0) {
                return null;
            }
            return t;
        };
    }
}
