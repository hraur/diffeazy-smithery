package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.preprocessor.Clipper;
import org.diffeazy.experiments.sampledata.Visit;
import org.diffeazy.experiments.stream.wrapper.java.JavaStream;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DpStreamClipTest {

    private static final DifferentialPrivacyBudget BUDGET = new DifferentialPrivacyBudget(1, 1);
    private static final Visit[] VISITS = new Visit[] {
            new Visit("a", 1),
            new Visit("c", 3),
            new Visit("b", 2),
            new Visit("localhost", 5),
            new Visit("home", 1),
            new Visit("away", 9)};

    @Test
    public void testNullBudget() {
        assertThrows(NullPointerException.class, () -> DpStream.of(null, JavaStream.of()));
    }

    @Test
    public void testInvalidClippingInterval() {
        long len = DpStream.of(BUDGET, JavaStream.of(VISITS))
                .preprocess(new Clipper<>(Visit::getTimestamp, 4, 2))
                .getStream()
                .count();

        assertEquals(0, len);
    }

    @Test
    public void testValidClippingInterval() {
        long len = DpStream.of(BUDGET, JavaStream.of(VISITS))
                .preprocess(new Clipper<>(Visit::getTimestamp, 2, 4))
                .getStream()
                .count();

        assertEquals(2, len);
    }

    @Test
    public void testValidClippingIntervalNoMatch() {
        long len = DpStream.of(BUDGET, JavaStream.of(VISITS))
                .preprocess(new Clipper<>(Visit::getTimestamp, 101, 103))
                .getStream()
                .count();

        assertEquals(0, len);
    }

    @Test
    public void testClipAfterMapping() {
        long len = DpStream.of(BUDGET, JavaStream.of(VISITS))
                .map(visit -> new Visit(visit.getUrl(), visit.getTimestamp() * 2 + 4))
                .preprocess(new Clipper<>(Visit::getTimestamp, 9, 15))
                .getStream()
                .count();

        assertEquals(2, len);
    }
}
