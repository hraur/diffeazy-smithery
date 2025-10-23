package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.aggregator.Counter;
import org.diffeazy.experiments.exception.DifferentialPrivacyExceedingBudgetException;
import org.diffeazy.experiments.mechanism.MechanismType;
import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.preprocessor.Clipper;
import org.diffeazy.experiments.result.DpResult;
import org.diffeazy.experiments.sampledata.Visit;
import org.diffeazy.experiments.stream.wrapper.java.JavaStream;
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
    public void testEmptyCount() {
        DpResult<Long> noisyCount = DpStream.of(new DifferentialPrivacyBudget(100, 100), JavaStream.of())
                .aggregate(new Counter<>(100));
        assertEquals(100, noisyCount.getEpsilon());
        assertEquals(0, noisyCount.getDelta());
        assertEquals(MechanismType.LAPLACIAN, noisyCount.getMechanismType());
        assertEquals(.0, noisyCount.getValue(), 1);
    }

    @Test
    public void testCount() {
        DpResult<Long> noisyCount = DpStream.of(new DifferentialPrivacyBudget(100, 100), JavaStream.of(VISITS))
                .aggregate(new Counter<>(100));
        assertEquals(100, noisyCount.getEpsilon());
        assertEquals(0, noisyCount.getDelta());
        assertEquals(MechanismType.LAPLACIAN, noisyCount.getMechanismType());
        assertEquals(6.0, noisyCount.getValue(), 1);
    }

    @Test
    public void testCountAfterClipping() {
        DpResult<Long> noisyCount = DpStream.of(new DifferentialPrivacyBudget(100, 100), JavaStream.of(VISITS))
                .preprocess(new Clipper<>(visit -> visit.getUrl().length(), 3, 7))
                .aggregate(new Counter<>(100));
        assertEquals(100, noisyCount.getEpsilon());
        assertEquals(0, noisyCount.getDelta());
        assertEquals(MechanismType.LAPLACIAN, noisyCount.getMechanismType());
        assertEquals(2.0, noisyCount.getValue(), 1);
    }

    @Test
    public void testCountBudgetExceeded() {
        DifferentialPrivacyBudget budget = new DifferentialPrivacyBudget(100, 100);

        DpStream.of(budget, JavaStream.of(VISITS)).aggregate(new Counter<>(70));

        assertThrows(DifferentialPrivacyExceedingBudgetException.class, () -> {
            DpStream.of(budget, JavaStream.of(VISITS)).aggregate(new Counter<>(70));
        });
    }
}
