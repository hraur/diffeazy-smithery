package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.stream.wrapper.StreamWrapper;

public class DpDoubleStream extends AbstractDpStream<Double, DpDoubleStream> {

    @Override
    protected DpDoubleStream newInstance(DifferentialPrivacyBudget budget, StreamWrapper<Double> stream) {
        return of(budget, stream);
    }

    public static DpDoubleStream of(DifferentialPrivacyBudget budget, StreamWrapper<Double> stream) {
        DpDoubleStream doubleStream = new DpDoubleStream();
        doubleStream.setDifferentialPrivacyBudget(budget);
        doubleStream.setStream(stream);
        return doubleStream;
    }
}
