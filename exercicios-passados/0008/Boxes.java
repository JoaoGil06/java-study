void main() {
    int perBox = 3;
    String[] typed = { "7", " 6 ", "0", "13" };

    for(int i = 0; i < typed.length; i++) {
        int numberOfItems = Integer.parseInt(typed[i].trim());

        int numberOfBoxes = boxesFor(numberOfItems, perBox);

        IO.println(numberOfItems + " items -> " + numberOfBoxes + " boxes");
    }
}

int boxesFor(int items, int perBox) {
    int numberOfBoxes = items / perBox;
    int remain = items % perBox;

    int boxExtra = remain > 0 ? 1 : 0;

    return numberOfBoxes + boxExtra;
}