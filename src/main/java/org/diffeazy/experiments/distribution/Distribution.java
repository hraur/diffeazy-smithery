package org.diffeazy.experiments.distribution;

/**
 * Interface for probabilistic distributions used to generate additive noise.
 */
public interface Distribution {
    /**
     * Returns a value with the distribution's corresponding probability.
     *
     * @return invidual value sampled from the distribution.
     */
    double sample();
}
