package org.diffeazy.experiments.preprocessor;

import org.diffeazy.experiments.stream.wrapper.MapperWrapper;

public interface DpPreprocessor<T, R> {

    MapperWrapper<T, R> getMapper();
}
