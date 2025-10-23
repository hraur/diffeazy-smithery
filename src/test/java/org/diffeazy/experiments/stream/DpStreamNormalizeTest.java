package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.preprocessor.Normalizer;
import org.diffeazy.experiments.sampledata.Visit;
import org.diffeazy.experiments.stream.wrapper.java.JavaStream;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DpStreamNormalizeTest {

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
    public void testInvalidNormalizeInterval() {
        assertThrows(IllegalArgumentException.class,
                () -> DpDoubleStream.of(BUDGET, JavaStream.of(NUMBERS))
                        .preprocess(new Normalizer<>(4.0, 2.0)));
    }

    @Test
    public void testValidNormalizeInterval() {
        List<Double> outsideOfInterval = new ArrayList<>();
        DpDoubleStream.of(BUDGET, JavaStream.of(NUMBERS))
                .preprocess(new Normalizer<>( 2., 7.))
                .getStream()
                .forEach(x -> {
                    if (x < .0 || x > 1.0) {
                        outsideOfInterval.add(x);
                    }
                });

        assertTrue(outsideOfInterval.isEmpty());
    }

    @Test
    public void testNormalizeAfterMapping() {
        List<Double> outsideOfInterval = new ArrayList<>();
        DpStream.of(BUDGET, JavaStream.of(VISITS))
                .map(visit -> visit.getTimestamp() * 2 + 3.5)
                .preprocess(new Normalizer<>(9.0, 15.0))
                .getStream()
                .forEach(x -> {
                    if (x < .0 || x > 1.0) {
                        outsideOfInterval.add(x);
                    }
                });

        assertTrue(outsideOfInterval.isEmpty());
    }
}

