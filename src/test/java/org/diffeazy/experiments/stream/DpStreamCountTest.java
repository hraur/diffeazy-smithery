package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.exception.DifferentialPrivacyExceedingBudgetException;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.sampledata.Visit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DpStreamCountTest {

    private static final Visit[] VISITS = new Visit[] {
            new Visit("a", 1),
            new Visit("c", 3),
            new Visit("b", 2),
            new Visit("localhost", 5),
            new Visit("home", 1),
            new Visit("away", 9)};

    @Test
    public void testCountBudgetExceeded() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget.Builder()
                .withEpsilonCapacity(1.0)
                .withDeltaCapacity(1.0)
                .withAvailableEpsilon(1.0)
                .withAvailableDelta(1.0)
                .build();

        double count = DpStream.of(budget, VISITS)
                .count(0.5)
                .getValue();

        assertThrows(DifferentialPrivacyExceedingBudgetException.class,
                () -> DpStream.of(budget, VISITS).count(0.6));
    }

    @Test
    public void testCountLargeBudget() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget.Builder()
                .withEpsilonCapacity(100_000.0)
                .withDeltaCapacity(1.0)
                .withAvailableEpsilon(100_000.0)
                .withAvailableDelta(1.0)
                .build();

        double countSum = 0;
        int n = 10_000;

        for (int i = 0; i < n; i++) {
            countSum = countSum + DpStream.of(budget, VISITS).count(1).getValue();
        }

        double count = countSum / n;

        assertEquals(VISITS.length, count, 1);
    }
}
