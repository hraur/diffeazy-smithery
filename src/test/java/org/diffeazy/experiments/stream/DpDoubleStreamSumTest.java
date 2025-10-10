package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.exception.DifferentialPrivacyExceedingBudgetException;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.sampledata.Visit;
import org.junit.jupiter.api.Test;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DpDoubleStreamSumTest {

    private static final Visit[] VISITS = new Visit[] {
            new Visit("a", 1),
            new Visit("c", 3),
            new Visit("b", 2),
            new Visit("localhost", 5),
            new Visit("home", 1),
            new Visit("away", 9)};

    @Test
    public void testSumBudgetExceeded() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget.Builder()
                .withEpsilonCapacity(1.0)
                .withDeltaCapacity(1.0)
                .withAvailableEpsilon(1.0)
                .withAvailableDelta(1.0)
                .build();

        double sum = DpStream.of(budget, VISITS)
                .mapToDouble(x -> 1.0 * x.getTimestamp())
                .sum(0.5)
                .getValue();

        assertThrows(DifferentialPrivacyExceedingBudgetException.class,
                () -> DpStream.of(budget, VISITS)
                        .mapToDouble(x -> 1.0 * x.getTimestamp())
                        .sum(0.6, 3, 7));
    }

    @Test
    public void testSumLargeBudget() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget.Builder()
                .withEpsilonCapacity(100_000.0)
                .withDeltaCapacity(1.0)
                .withAvailableEpsilon(100_000.0)
                .withAvailableDelta(1.0)
                .build();

        double totalSum = 0;
        int n = 10_000;

        for (int i = 0; i < n; i++) {
            totalSum = totalSum + DpStream.of(budget, VISITS)
                    .mapToDouble(x -> 1.0 * x.getTimestamp())
                    .clip(Function.identity(), 2.0, 6.0)
                    .sum(1)
                    .getValue();
        }
        double sum = totalSum / n;

        assertEquals(10.0, sum, 1);
    }

    @Test
    public void testSumClampedLargeBudget() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget.Builder()
                .withEpsilonCapacity(100_000.0)
                .withDeltaCapacity(1.0)
                .withAvailableEpsilon(100_000.0)
                .withAvailableDelta(1.0)
                .build();

        double totalSum = 0;
        int n = 10_000;

        for (int i = 0; i < n; i++) {
            totalSum = totalSum + DpStream.of(budget, VISITS)
                    .mapToDouble(x -> 1.0 * x.getTimestamp())
                    .sum(1, 2.0, 6.0)
                    .getValue();
        }
        double sum = totalSum / n;

        assertEquals(20.0, sum, 1);
    }
}
