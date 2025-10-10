package org.diffeazy.experiments.distribution;

import java.util.Random;
import java.util.random.RandomGenerator;

/**
 * Normal distribution with mean 0 and variance sigma squared (i.e. N(0, s^2)).
 * E[N(0, s^2)] = 0
 * Var[N(0, s^2)] = s^2
 */
public class GaussianDistribution implements Distribution {

    private double sigma;
    private RandomGenerator random;

    private GaussianDistribution(double sigma) {
        this.sigma = sigma;
        this.random = new Random();
    }

    @Override
    public double sample() {
        return sigma * random.nextGaussian();
    }

    public static GaussianDistribution withVariance(double sigmaSquared) {
        return new GaussianDistribution(Math.sqrt(sigmaSquared));
    }
}
