package delivery;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StopTest {

    // Lisboa (1 parcel) > Coimbra (3) > Porto (2)
    private final Stop porto = new Stop("Porto", 2, null);
    private final Stop coimbra = new Stop("Coimbra", 3, porto);
    private final Stop lisboa = new Stop("Lisboa", 1, coimbra);

    // ---------- A: countStops ----------

    @Test
    void countsEveryStopToTheEnd() {
        assertEquals(3, lisboa.countStops());
    }

    @Test
    void countsFromTheStopWhereYouAsk() {
        assertEquals(2, coimbra.countStops());
        assertEquals(1, porto.countStops());
    }

    @Test
    void aStopWithNoParcelsStillCounts() {
        Stop route = new Stop("Braga", 0, new Stop("Faro", 0, null));
        assertEquals(2, route.countStops());
    }

    // ---------- B: firstCityWithAtLeast ----------

    @Test
    void findsTheFirstStopWithEnoughParcels() {
        assertEquals("Coimbra", lisboa.firstCityWithAtLeast(2));
    }

    @Test
    void theStopWhereYouAskCanBeTheAnswer() {
        assertEquals("Lisboa", lisboa.firstCityWithAtLeast(1));
    }

    @Test
    void zeroOrNegativeMinimumMeansAnyStop() {
        assertEquals("Coimbra", coimbra.firstCityWithAtLeast(0));
        assertEquals("Coimbra", coimbra.firstCityWithAtLeast(-1));
    }

    @Test
    void noStopWithEnoughParcelsGivesNull() {
        assertNull(lisboa.firstCityWithAtLeast(4));
    }

    // ---------- C: returnRoute ----------

    @Test
    void wayBackStartsAtTheLastStop() {
        assertEquals("Porto > Coimbra > Lisboa", lisboa.returnRoute());
    }

    @Test
    void wayBackOfTheLastStopIsJustItsCity() {
        assertEquals("Porto", porto.returnRoute());
    }

    // ---------- D: positionOf ----------

    @Test
    void positionCountsThisStopAsOne() {
        assertEquals(1, lisboa.positionOf("Lisboa"));
        assertEquals(2, lisboa.positionOf("Coimbra"));
        assertEquals(3, lisboa.positionOf("Porto"));
    }

    @Test
    void positionCountsFromTheStopWhereYouAsk() {
        assertEquals(2, coimbra.positionOf("Porto"));
    }

    @Test
    void cityNotOnTheRouteGivesZero() {
        assertEquals(0, lisboa.positionOf("Faro"));
    }

    @Test
    void cityBeforeTheStopWhereYouAskGivesZero() {
        assertEquals(0, coimbra.positionOf("Lisboa"));
    }
}
