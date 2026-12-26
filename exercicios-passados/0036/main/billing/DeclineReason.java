package billing;

/** Why a card was refused. Already done: do not change it. */
public enum DeclineReason {
    NO_FUNDS,
    CARD_EXPIRED,
    CARD_BLOCKED
}
