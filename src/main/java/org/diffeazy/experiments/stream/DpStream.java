package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;

import java.util.function.Function;
import java.util.stream.Stream;

public class DpStream<T> extends AbstractDpStream<T, DpStream<T>> {

    public <R> DpStream<R> map(Function<? super T, ? extends R> mapper) {
        return DpStream.of(getBudget(), getStream().map(mapper));
    }

    public DpDoubleStream mapToDouble(Function<? super T, Double> mapper) {
        return DpDoubleStream.of(getBudget(), getStream().map(mapper));
    }

    @Override
    protected DpStream<T> newInstance(DifferentialPrivacyBudget budget, Stream<T> stream) {
        return of(budget, stream);
    }

    public static <T> DpStream<T> of(DifferentialPrivacyBudget budget, T... values) {
        return of(budget, Stream.of(values));
    }

    public static <T> DpStream<T> of(DifferentialPrivacyBudget budget, Stream<T> stream) {
        DpStream<T> dpStream = new DpStream<>();
        dpStream.setDifferentialPrivacyBudget(budget);
        dpStream.setStream(stream);
        return dpStream;
    }
}