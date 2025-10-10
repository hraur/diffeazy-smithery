package org.diffeazy.experiments.distribution;

import java.util.Random;
import java.util.random.RandomGenerator;

/**
 * Exponential distribution with parameter lambda (i.e. Exp(lambda)).
 * E[Exp(lambda)] = 1 / lambda
 * Var[Exp(lambda)] = 1 / lambda^2
 */
public class ExponentialDistribution implements Distribution {

    private double mean;
    private RandomGenerator random;

    private ExponentialDistribution(double mean) {
        this.random = new Random();
        this.mean = mean;
    }

    @Override
    public double sample() {
        return -mean * Math.log(random.nextDouble());
    }

    public static ExponentialDistribution withRate(double lambda) {
        if (lambda <= .0) {
            throw new IllegalArgumentException("Lambda parameter must be positive.");
        }
        return new ExponentialDistribution(1.0 / lambda);
    }

    public static ExponentialDistribution withMean(double mean) {
        if (mean <= .0) {
            throw new IllegalArgumentException("Mean parameter must be positive");
        }
        return new ExponentialDistribution(mean);
    }
}
