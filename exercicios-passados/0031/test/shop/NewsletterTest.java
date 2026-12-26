package shop;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

class NewsletterTest {

    @Test
    void keepsTheFirstOfEachEmail() {
        assertEquals(List.of("rita@shop.pt", "joao@shop.pt"),
                Newsletter.uniqueEmails(List.of("rita@shop.pt", "joao@shop.pt", "rita@shop.pt")));
    }

    @Test
    void noEmailsGivesAnEmptyList() {
        assertEquals(List.of(), Newsletter.uniqueEmails(List.of()));
    }

    @Test
    void rejectsNullEmails() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> Newsletter.uniqueEmails(null));
        assertEquals("Emails are required", e.getMessage());
    }

    @Test
    void handlesManyEmailsQuickly() {
        List<String> emails = new ArrayList<>();
        for (int i = 0; i < 200_000; i++) {
            emails.add("customer" + i + "@shop.pt");
        }
        List<String> unique = assertTimeoutPreemptively(Duration.ofSeconds(2), () -> Newsletter.uniqueEmails(emails));
        assertEquals(200_000, unique.size());
    }
}
