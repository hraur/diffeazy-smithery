package org.diffeazy.experiments.result;

import org.diffeazy.experiments.mechanism.MechanismType;

public class DpResult<T> {

    private T value;
    private MechanismType mechanismType;
    private double epsilon;
    private double delta;

    public T getValue() {
        return value;
    }

    public MechanismType getMechanismType() {
        return mechanismType;
    }

    public double getEpsilon() {
        return epsilon;
    }

    public double getDelta() {
        return delta;
    }

    public static class Builder<T> {
        private T value;
        private MechanismType mechanismType;
        private double epsilon;
        private double delta;

        public Builder<T> withValue(T value) {
            this.value = value;
            return this;
        }

        public Builder<T> withMechanismType(MechanismType mechanismType) {
            this.mechanismType = mechanismType;
            return this;
        }

        public Builder<T> withEpsilon(double epsilon) {
            this.epsilon = epsilon;
            return this;
        }

        public Builder<T> withDelta(double delta) {
            this.delta = delta;
            return this;
        }

        public DpResult<T> build() {
            DpResult<T> result = new DpResult<>();
            result.value = value;
            result.mechanismType = mechanismType;
            result.epsilon = epsilon;
            result.delta = delta;
            return result;
        }
    }
}
