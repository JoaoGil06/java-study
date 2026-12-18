void main() {
    String[] inputs = { "BLACK25", "  black25 ", "Black25!", "" };

    for(int i = 0; i < inputs.length; i++) {
        boolean isInputValid = isValid(inputs[i]);

        IO.println("[" + inputs[i] + "]" + (isInputValid ? " valid" : " invalid" ));
    }
}

boolean isValid(String str) {
    String baseStr = "BLACK25";

    String sanitized = str.trim().toUpperCase();

    return sanitized.equals(baseStr);

}