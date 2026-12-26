package billing;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ChargeReportTest {

    // Step 3
    @Test
    void laterChangesOutsideDoNotReachTheReport() {
        List<String> toRetry = new ArrayList<>(List.of("C-102"));
        List<String> needNewCard = new ArrayList<>(List.of("C-103"));
        ChargeReport report = new ChargeReport(1, toRetry, needNewCard);

        toRetry.clear();
        needNewCard.add("C-104");

        assertEquals(List.of("C-102"), report.toRetry());
        assertEquals(List.of("C-103"), report.needNewCard());
    }

    @Test
    void nobodyCanChangeTheListsOfTheReport() {
        ChargeReport report = new ChargeReport(1, new ArrayList<>(), new ArrayList<>());
        assertThrows(UnsupportedOperationException.class, () -> report.toRetry().add("C-104"));
        assertThrows(UnsupportedOperationException.class, () -> report.needNewCard().add("C-104"));
    }
}
