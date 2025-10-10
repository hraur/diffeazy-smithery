package org.diffeazy.experiments.mechanism;

import org.diffeazy.experiments.distribution.LaplaceDistribution;

/**
 * Laplace Mechanism that samples from Laplacian distribution
 * with beta parameter = sensitivity / epsilon.
 */
public class LaplacianMechanism {

    public double get(double sensitivity, double epsilon) {
        return LaplaceDistribution.withScale(sensitivity / epsilon)
                .sample();
    }
}
