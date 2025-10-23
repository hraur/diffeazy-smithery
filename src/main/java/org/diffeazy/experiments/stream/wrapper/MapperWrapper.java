package org.diffeazy.experiments.stream.wrapper;

@FunctionalInterface
public interface MapperWrapper<T, R> {

    R map(T t);
}
