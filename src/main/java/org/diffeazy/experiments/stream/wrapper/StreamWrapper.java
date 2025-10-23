package org.diffeazy.experiments.stream.wrapper;

public interface StreamWrapper<T> {

    <R> StreamWrapper<R> map(MapperWrapper<? super T, ? extends R> mapper);

    StreamWrapper<T> filter(PredicateWrapper<? super T> predicate);

    void forEach(ConsumerWrapper<? super T> consumer);

    // todo: to be removed, for testing
    long count();
}