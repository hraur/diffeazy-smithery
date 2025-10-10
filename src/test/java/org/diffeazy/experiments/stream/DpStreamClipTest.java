package org.diffeazy.experiments.stream;

import org.diffeazy.experiments.policy.DifferentialPrivacyBudget;
import org.diffeazy.experiments.sampledata.Visit;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DpStreamClipTest {

    private static final DifferentialPrivacyBudget BUDGET = new DifferentialPrivacyBudget.Builder()
            .withEpsilonCapacity(1.0)
            .withDeltaCapacity(1.0)
            .withAvailableEpsilon(1.0)
            .withAvailableDelta(1.0)
            .build();
    private static final Visit[] VISITS = new Visit[] {
            new Visit("a", 1),
            new Visit("c", 3),
            new Visit("b", 2),
            new Visit("localhost", 5),
            new Visit("home", 1),
            new Visit("away", 9)};

    @Test
    public void testNullBudget() {
        assertThrows(NullPointerException.class, () -> DpStream.of(null, Stream.of()));
    }

    @Test
    public void testInvalidClippingInterval() {
        List<Visit> visits = DpStream.of(BUDGET, VISITS)
                .clip(Visit::getTimestamp, 4, 2)
                .collect(Collectors.toList());

        assertTrue(visits.isEmpty());
    }

    @Test
    public void testValidClippingInterval() {
        List<Visit> visits = DpStream.of(BUDGET, VISITS)
                .clip(Visit::getTimestamp, 2, 4)
                .collect(Collectors.toList());

        assertEquals(2, visits.size());
    }

    @Test
    public void testValidClippingIntervalNoMatch() {
        List<Visit> visits = DpStream.of(BUDGET, VISITS)
                .clip(Visit::getTimestamp, 101, 103)
                .collect(Collectors.toList());

        assertEquals(0, visits.size());
    }

    @Test
    public void testClipAfterMapping() {
        List<Visit> visits = DpStream.of(BUDGET, VISITS)
                .map(visit -> new Visit(visit.getUrl(), visit.getTimestamp() * 2 + 4))
                .clip(Visit::getTimestamp, 9, 15)
                .collect(Collectors.toList());

        assertEquals(2, visits.size());
    }
}
