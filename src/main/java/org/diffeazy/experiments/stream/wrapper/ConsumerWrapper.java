package org.diffeazy.experiments.stream.wrapper;

@FunctionalInterface
public interface ConsumerWrapper<T> {

    void consume(T t);
}
