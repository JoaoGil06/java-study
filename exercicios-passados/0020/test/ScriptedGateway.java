import java.math.BigDecimal;

/**
 * A fake gateway for tests. It answers each charge with the next value of the array,
 * and counts how many times it was called.
 */
class ScriptedGateway implements PaymentGateway {

    private final boolean[] answers;
    private int calls;

    ScriptedGateway(boolean[] answers) {
        this.answers = answers;
    }

    @Override
    public boolean charge(BigDecimal amount) {
        if (calls >= answers.length) {
            throw new IllegalStateException("Gateway called too many times: " + (calls + 1));
        }
        boolean answer = answers[calls];
        calls++;
        return answer;
    }

    int calls() {
        return calls;
    }
}
