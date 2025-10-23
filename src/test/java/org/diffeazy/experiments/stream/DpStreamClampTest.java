package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.preprocessor.Clamper;
import org.diffeazy.experiments.sampledata.Visit;
import org.diffeazy.experiments.stream.wrapper.java.JavaStream;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DpStreamClampTest {

    private static final DifferentialPrivacyBudget BUDGET = new DifferentialPrivacyBudget(1, 1);
    private static final Double[] NUMBERS = new Double[] {1., 3., 2., 5., 1., 9.};
    private static final Visit[] VISITS = new Visit[] {
            new Visit("a", 1),
            new Visit("c", 3),
            new Visit("b", 2),
            new Visit("localhost", 5),
            new Visit("home", 1),
            new Visit("away", 9)};

    @Test
    public void testInvalidClampingInterval() {
        assertThrows(IllegalArgumentException.class,
                () -> DpDoubleStream.of(BUDGET, JavaStream.of(NUMBERS))
                .preprocess(new Clamper<>(4.0, 2.0)));
    }

    @Test
    public void testValidClampingInterval() {
        List<Double> outsideOfInterval = new ArrayList<>();
        DpDoubleStream.of(BUDGET, JavaStream.of(NUMBERS))
                .preprocess(new Clamper<>( 2., 7.))
                .getStream()
                .forEach(x -> {
                    if (x < 2.0 || x > 7.0) {
                        outsideOfInterval.add(x);
                    }
                });

        assertTrue(outsideOfInterval.isEmpty());
    }

    @Test
    public void testClampAfterMapping() {
        List<Integer> outsideOfInterval = new ArrayList<>();
        DpStream.of(BUDGET, JavaStream.of(VISITS))
                .map(visit -> visit.getTimestamp() * 2 + 4)
                .preprocess(new Clamper<>(9, 15))
                .getStream()
                .forEach(x -> {
                    if (x < 9 || x > 15) {
                        outsideOfInterval.add(x);
                    }
                });

        assertTrue(outsideOfInterval.isEmpty());
    }
}
