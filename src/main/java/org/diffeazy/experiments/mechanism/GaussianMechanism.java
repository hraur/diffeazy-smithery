package org.diffeazy.experiments.mechanism;

import org.diffeazy.experiments.distribution.GaussianDistribution;

public class GaussianMechanism {

    public double get(double sensitivity, double epsilon, double delta) {
        double denominator = 2.0 * sensitivity * sensitivity * Math.log(1.25 / delta);
        double nominator = epsilon * epsilon;
        return GaussianDistribution.withVariance(denominator / nominator)
                .sample();
    }
}
