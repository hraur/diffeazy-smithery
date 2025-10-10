package org.diffeazy.experiments.distribution;

/**
 * Laplace distribution with loc = 0 and parameter beta (i.e. Lap(0, beta)).
 * E[Lap(0, beta)] = 0
 * Var[Lap(0, beta)] = 2beta^2
 */
public class LaplaceDistribution implements Distribution {

    private ExponentialDistribution exponentialDistribution;
    private double beta = 1.0;

    private LaplaceDistribution(double beta) {
        this.exponentialDistribution = ExponentialDistribution.withMean(beta);
        this.beta = beta;
    }

    @Override
    public double sample() {
        double e1 = exponentialDistribution.sample();
        double e2 = exponentialDistribution.sample();
        return e1 - e2;
    }

    public static LaplaceDistribution withScale(double beta) {
        return new LaplaceDistribution(beta);
    }
}
