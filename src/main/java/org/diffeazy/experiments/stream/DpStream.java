package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.stream.wrapper.MapperWrapper;
import org.diffeazy.experiments.stream.wrapper.StreamWrapper;

public class DpStream<T> extends AbstractDpStream<T, DpStream<T>> {

    public <R> DpStream<R> map(MapperWrapper<? super T, ? extends R> mapper) {
        return of(getBudget(), getStream().map(mapper));
    }

    @Override
    protected DpStream<T> newInstance(DifferentialPrivacyBudget budget, StreamWrapper<T> stream) {
        return of(budget, stream);
    }

    public static <T> DpStream<T> of(DifferentialPrivacyBudget budget, StreamWrapper<T> stream) {
        DpStream<T> dpStream = new DpStream<>();
        dpStream.setDifferentialPrivacyBudget(budget);
        dpStream.setStream(stream);
        return dpStream;
    }
}