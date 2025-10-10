package org.diffeazy.experiments.policy;

import org.diffeazy.experiments.exception.DifferentialPrivacyExceedingBudgetException;

import java.util.concurrent.atomic.DoubleAdder;

public class DifferentialPrivacyBudget {

    private final double epsilonCapacity;
    private final double deltaCapacity;
    private DoubleAdder availableEpsilon = new DoubleAdder();
    private DoubleAdder availableDelta = new DoubleAdder();

    public DifferentialPrivacyBudget(double epsilonCapacity, double deltaCapacity) {
        this.epsilonCapacity = epsilonCapacity;
        this.deltaCapacity = deltaCapacity;
        this.availableEpsilon.add(epsilonCapacity);
        this.availableDelta.add(deltaCapacity);
    }

    public void spend(double epsilon) {
        if (epsilon > this.availableEpsilon.doubleValue()) {
            throw new DifferentialPrivacyExceedingBudgetException("epsilon", epsilon, this.availableEpsilon.doubleValue());
        }
        this.availableEpsilon.add(-epsilon);
    }

    public void spend(double epsilon, double delta) {
        if (delta > this.availableDelta.doubleValue()) {
            throw new DifferentialPrivacyExceedingBudgetException("delta", delta, this.availableDelta.doubleValue());
        }

        this.spend(epsilon);
        this.availableDelta.add(-delta);
    }

    public void refill() {
        setAvailableEpsilon(epsilonCapacity);
        setAvailableDelta(deltaCapacity);
    }

    private void setAvailableEpsilon(double availableEpsilon) {
        this.availableEpsilon = new DoubleAdder();
        this.availableEpsilon.add(availableEpsilon);
    }

    private void setAvailableDelta(double availableDelta) {
        this.availableDelta = new DoubleAdder();
        this.availableDelta.add(availableDelta);
    }

    public static class Builder {
        private Double epsilonCapacity;
        private Double deltaCapacity;
        private Double availableEpsilon;
        private Double availableDelta;

        public Builder withEpsilonCapacity(Double epsilonCapacity) {
            this.epsilonCapacity = epsilonCapacity;
            return this;
        }

        public Builder withDeltaCapacity(Double deltaCapacity) {
            this.deltaCapacity = deltaCapacity;
            return this;
        }

        public Builder withAvailableEpsilon(Double availableEpsilon) {
            this.availableEpsilon = availableEpsilon;
            return this;
        }

        public Builder withAvailableDelta(Double availableDelta) {
            this.availableDelta = availableDelta;
            return this;
        }

        public DifferentialPrivacyBudget build() {
            DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget(epsilonCapacity, deltaCapacity);
            if (availableEpsilon != null) {
                budget.setAvailableEpsilon(availableEpsilon);
            }
            if (availableDelta != null) {
                budget.setAvailableDelta(availableDelta);
            }
            return budget;
        }
    }
}
