package org.diffeazy.experiments.stream.wrapper;

@FunctionalInterface
public interface PredicateWrapper<T> {

    boolean test(T t);
}
