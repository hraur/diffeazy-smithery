package org.diffeazy.experiments.exception;

public class DifferentialPrivacyExceedingBudgetException extends RuntimeException {

    public DifferentialPrivacyExceedingBudgetException(String param, double required, double limit) {
        super(String.format("Privacy Budget for %s parameter is exceeded. Required: %.5f, Available: %.5f",
                param, required, limit));
    }
}
