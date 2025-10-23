package org.diffeazy.experiments.aggregator;

import org.diffeazy.experiments.result.DpResult;

public interface DpAggregator<T, R> {

     void aggregate(T t);

     double getSensitivity();

     double getEpsilon();

     DpResult<R> get();
}
