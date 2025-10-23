package org.diffeazy.experiments.stream.wrapper.java;

import org.diffeazy.experiments.stream.wrapper.ConsumerWrapper;
import org.diffeazy.experiments.stream.wrapper.MapperWrapper;
import org.diffeazy.experiments.stream.wrapper.PredicateWrapper;
import org.diffeazy.experiments.stream.wrapper.StreamWrapper;

import java.util.stream.Stream;

public class JavaStream<T> implements StreamWrapper<T> {

    private Stream<T> stream;

    private JavaStream (Stream<T> stream) {
        this.stream = stream;
    }

    @Override
    public <R> StreamWrapper<R> map(MapperWrapper<? super T, ? extends R> mapper) {
        return new JavaStream<>(stream.map(mapper::map));
    }

    @Override
    public StreamWrapper<T> filter(PredicateWrapper<? super T> predicate) {
        return new JavaStream<>(stream.filter(predicate::test));
    }

    @Override
    public void forEach(ConsumerWrapper<? super T> consumer) {
        stream.forEach(consumer::consume);
    }

    @Override
    public long count() {
        return stream.count();
    }

    public static <T> JavaStream<T> of(T... values) {
        return new JavaStream<>(Stream.of(values));
    }

    public static <T> JavaStream<T> of(Stream<T> stream) {
        return new JavaStream<>(stream);
    }
}
